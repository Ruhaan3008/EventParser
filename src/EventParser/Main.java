package EventParser;

import EventParser.EventTable.EventTable;
import EventParser.Frontend.App;
import EventParser.Frontend.Console;
import EventParser.Parser.Parser;

public class Main {
    public static final String DEFAULT_FILE_PATH = "res/historicalData.txt";

    public static void main(String[] args){
        Console console = new Console();

        String path;
        if (args.length == 1){
            console.printLine("Switching to file at: " + args[0]);
            path = args[0];
        }
        else {
            if (args.length > 1) {
                console.printLine("You passed too many arguments.");
                console.printLine("Defaulting to read file at: " + DEFAULT_FILE_PATH);
            }
            path = DEFAULT_FILE_PATH;
        }

        try {
            Parser parser = new Parser(path);
            parser.parse();

            EventTable eventTable = new EventTable();
            eventTable.addEvents(parser.getTokenList());

            App app = new App(console, eventTable);
            app.run();
        } catch (Exception e){
            console.printLine("There was a parsing the file at : " + path);
            console.printLine(e.getMessage());
        }
    }
}
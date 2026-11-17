package EventParser;

import EventParser.EventTable.EventTable;
import EventParser.EventTable.SearchCriteria;
import EventParser.Frontend.App;
import EventParser.Frontend.Console;
import EventParser.Parser.Parser;

import java.text.ParseException;

public class Main {
    public static final String DEFAULT_FILE_PATH = "res/historicalData.txt";

    public static void main(String[] args){
        String path;
        if (args.length == 1){
            path = args[0];
        }
        else {
            if (args.length > 1){
                System.out.println("You passed too many arguments.");
                System.out.println("Defaulting to read file at: " + DEFAULT_FILE_PATH);
            }
            path = DEFAULT_FILE_PATH;
        }

        Console console = new Console();

        try {
            Parser parser = new Parser(path);
            parser.Parse();

            EventTable eventTable = new EventTable();
            eventTable.AddEvents(parser.GetTokenList());

            var res = eventTable.Search(SearchCriteria.CATEGORY, "Law");


            App app = new App(eventTable);
            app.Run();

            for (var str : res){
                //console.printLine(str.toString(true));
            }
        } catch (ParseException e){
            System.out.println(e.getMessage());
        }
    }
}
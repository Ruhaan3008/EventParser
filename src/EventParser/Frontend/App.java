package EventParser.Frontend;

import EventParser.EventTable.EventTable;

public class App {
    private Console console;

    public AppContext context;

    private EventTable eventTable;

    private Menu mainMenu = new MainMenu();

    public Console GetConsole() {return console;}

    public boolean ShouldRun = true;

    public App(EventTable eventTable){
        this.eventTable = eventTable;
        console = new Console();

        context = new AppContext(this, console);
    }

    public void Run(){
        while (ShouldRun) {
            for (int i = 0; i < mainMenu.OptionCount(); i++) {
                console.printLine(mainMenu.Options(i));
            }

            int input = console.readInt("Select an Option: ");

            var func = mainMenu.OptionFunction(input - 1);
            func.apply(context);
        }
    }
}

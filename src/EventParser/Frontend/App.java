package EventParser.Frontend;

import EventParser.EventTable.EventTable;

public class App {
    public static final int MENU_OPTION_SPACING = 12;
    private Console console;

    public AppContext context;

    private EventTable eventTable;

    private Menu menu = new MainMenu();

    public boolean ShouldRun = true;

    public App(Console console, EventTable eventTable){
        this.console = console;
        this.eventTable = eventTable;

        context = new AppContext(this, console, eventTable);
    }

    public void run(){
        while (ShouldRun) {
            console.printLine(menu.heading());
            for (int i = 0; i < menu.optionCount(); i++) {
                StringBuilder str = new StringBuilder(menu.options(i));

                int spacingCount = MENU_OPTION_SPACING - menu.options(i).length();
                spacingCount = Math.max(spacingCount, 0);

                str.append(".".repeat(spacingCount));
                str.append(i + 1);

                console.printLine(str.toString());
            }

            int input = console.readInt("Select an Option: ");
            try {
                var func = menu.optionFunction(input - 1);
                func.apply(context);
            } catch (RuntimeException e) {
                console.printLine("Invalid option selected!!");
            }
        }
    }

    public void switchMenu(Menu menu){
        this.menu = menu;
    }
}

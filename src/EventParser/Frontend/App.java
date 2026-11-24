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

    public void Run(){
        while (ShouldRun) {
            console.printLine(menu.Heading());
            for (int i = 0; i < menu.OptionCount(); i++) {
                StringBuilder str = new StringBuilder(menu.Options(i));

                int spacingCount = MENU_OPTION_SPACING - menu.Options(i).length();
                spacingCount = Math.max(spacingCount, 0);

                str.append(".".repeat(spacingCount));
                str.append(i + 1);

                console.printLine(str.toString());
            }

            int input = console.readInt("Select an Option: ");
            try {
                var func = menu.OptionFunction(input - 1);
                func.apply(context);
            } catch (RuntimeException e) {
                console.printLine("Invalid option selected!!");
            }
        }
    }

    public void SwitchMenu(Menu menu){
        this.menu = menu;
    }
}

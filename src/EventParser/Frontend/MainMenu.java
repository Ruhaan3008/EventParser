package EventParser.Frontend;

import EventParser.Event;
import EventParser.EventPrintFormat;
import EventParser.EventTable.SearchCriteria;
import EventParser.EventTable.YearSpan;

import java.util.List;
import java.util.function.Function;

public class MainMenu implements Menu {
    public String heading(){ return "Historical Event Menu";}
    private final String[] options = {
            "List",
            "Select",
            "Search",
            "Exit"
    };

    //source here
    //https://stackoverflow.com/questions/75513275/how-do-i-create-a-list-of-functions-in-java
    //note this can only be a list, making it an array just errors out
    private List<Function<AppContext, Boolean>> functions = List.of(
            MainMenu::listFunction,
            MainMenu::selectFunction,
            MainMenu::searchFunction,
            MainMenu::exitFunction
    );

    @Override
    public int optionCount() {
        return options.length;
    }

    @Override
    public String options(int index){
        if (index >= options.length || index < 0){
            return "";
        }

        return options[index];
    }

    @Override
    public Function<AppContext, Boolean> optionFunction(int index){
        if (index >= functions.toArray().length|| index < 0){
            throw new RuntimeException("Error, wrong option selected");
        }

        return functions.get(index);
    }

    public static boolean listFunction(AppContext context){
        int startYear = context.readInt("Enter start year: ");
        int endYear = context.readInt("Enter end year: ");

        if (startYear > endYear){
            context.printLine("You have entered the year in the wrong order, but it will be corrected for you.");
        }

        YearSpan yearSpan = new YearSpan(startYear, endYear);

        context.printLine("Searching Events between " + yearSpan.startYear + " and " + yearSpan.endYear);

        var events = context.search(SearchCriteria.YEAR_SPAN, yearSpan);

        if (events.length <= 0){
            StringBuilder str = new StringBuilder("No event in were found between ");
            str.append(yearSpan.startYear);
            str.append(" and ");
            str.append(yearSpan.endYear);

            context.printLine(str.toString());
            return false;
        }

        context.printLine();

        context.printLine(Event.toStringTableHeading());
        for (var event : events){
            context.printLine(event.toString(EventPrintFormat.TABLE));
        }

        context.printLine();

        return true;
    }

    public static boolean selectFunction(AppContext context){
        int year = context.readInt("Enter a Year: ");
        var events = context.search(SearchCriteria.YEAR, year);
        if (events.length == 0){
            context.printLine("No event found found for Year " + year);
            return false;
        }
        else if (events.length > 1){
            context.printLine("Multiple events were found for this year.");
            context.printLine();
        }

        for (var event : events){
            context.printLine();
            context.printLine(event.toString(EventPrintFormat.SUMMARY));
            context.printLine();
        }

        return true;
    }

    public static boolean searchFunction(AppContext context){
        context.switchMenu(new SearchMenu());
        return true;
    }

    public static boolean exitFunction(AppContext context){
        context.printLine("Closing the Program...");
        context.stopApp();
        return true;
    }
}

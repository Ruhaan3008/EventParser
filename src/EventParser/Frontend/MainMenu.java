package EventParser.Frontend;

import EventParser.Event;
import EventParser.EventPrintFormat;
import EventParser.EventTable.SearchCriteria;
import EventParser.EventTable.YearSpan;

import java.util.List;
import java.util.function.Function;

public class MainMenu implements Menu {
    public String Heading(){ return "Historical Event Menu";}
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
            MainMenu::ListFunction,
            MainMenu::SelectFunction,
            MainMenu::SearchFunction,
            MainMenu::ExitFunction
    );

    @Override
    public int OptionCount() {
        return options.length;
    }

    @Override
    public String Options(int index){
        if (index >= options.length || index < 0){
            return "";
        }

        return options[index];
    }

    @Override
    public Function<AppContext, Boolean> OptionFunction(int index){
        if (index >= functions.toArray().length|| index < 0){
            throw new RuntimeException("Error, wrong option selected");
        }

        return functions.get(index);
    }

    public static boolean ListFunction(AppContext context){
        int startYear = context.ReadInt("Enter start year: ");
        int endYear = context.ReadInt("Enter end year: ");

        if (startYear > endYear){
            context.printLine("You have entered the year in the wrong order, but it will be corrected for you.");
        }

        YearSpan yearSpan = new YearSpan(startYear, endYear);

        context.printLine("Searching Events between " + yearSpan.startYear + " and " + yearSpan.endYear);

        var events = context.Search(SearchCriteria.YEAR_SPAN, yearSpan);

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

    public static boolean SelectFunction(AppContext context){
        int year = context.ReadInt("Enter a Year: ");
        var events = context.Search(SearchCriteria.YEAR, year);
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

    public static boolean SearchFunction(AppContext context){
        context.SwitchMenu(new SearchMenu());
        return true;
    }

    public static boolean ExitFunction(AppContext context){
        context.printLine("Closing the Program...");
        context.StopApp();
        return true;
    }
}

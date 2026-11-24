package EventParser.Frontend;

import EventParser.Event;
import EventParser.EventPrintFormat;
import EventParser.EventTable.SearchCriteria;

import java.util.List;
import java.util.function.Function;

public class SearchMenu implements Menu {
    public String heading() {return "Search Events by: ";}
    private String[] options = {
            "Country",
            "Category",
            "Main Menu"
    };

    private List<Function<AppContext, Boolean>> functions = List.of(
            SearchMenu::searchCountry,
            SearchMenu::searchCategory,
            SearchMenu::exit
    );

    @Override
    public int optionCount() {return 3;}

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

    public static boolean searchCountry(AppContext context){
        String country = context.readString("Enter a Country: ");

        var events = context.search(SearchCriteria.COUNTRY, country);;

        if (events.length == 0){
            context.printLine("No results found for : " + country);
            return false;
        }

        context.printLine();

        context.printLine(Event.toStringCountrySearchHeading());

        context.printLine(events[0].toStringCountrySearch(true, events.length));
        for (int i = 1; i < events.length; i++){
            Event event = events[i];
            context.printLine(event.toString(EventPrintFormat.COUNTRY_SEARCH));
        }

        context.printLine();

        return true;
    }

    public static boolean searchCategory(AppContext context){
        String category = context.readString("Enter a Category: ");

        var events = context.search(SearchCriteria.CATEGORY, category);

        if (events.length == 0){
            context.printLine("No results found for : " + category);
            return false;
        }

        context.printLine();

        context.printLine(Event.toStringCategorySearchHeading());

        context.printLine(events[0].toStringCategorySearch(true));
        for (int i = 1; i < events.length; i++){
            Event event = events[i];
            context.printLine(event.toString(EventPrintFormat.CATEGORY_SEARCH));
        }

        context.printLine();

        return true;
    }

    public static boolean exit(AppContext context){
        context.printLine("Returning to Main Menu");
        context.printLine();

        context.switchMenu(new MainMenu());
        return true;
    }
}

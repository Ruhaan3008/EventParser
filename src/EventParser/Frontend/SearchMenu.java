package EventParser.Frontend;

import EventParser.EventTable.SearchCriteria;

import java.util.List;
import java.util.function.Function;

public class SearchMenu implements Menu {
    public String Heading() {return "Search Events by: ";}
    private String[] options = {
            "Country",
            "Category",
            "Main Menu"
    };

    private List<Function<AppContext, Boolean>> functions = List.of(
            SearchMenu::SearchCountry,
            SearchMenu::SearchCategory,
            SearchMenu::Exit
    );

    @Override
    public int OptionCount() {return 3;}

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

    public static boolean SearchCountry(AppContext context){
        String country = context.ReadString("Enter a Country: ");

        var events = context.Search(SearchCriteria.COUNTRY, country);;

        if (events.length == 0){
            context.printLine("No results found for : " + country);
            return false;
        }

        for (var event :events){
            context.printLine(event.toString());
        }

        return true;
    }

    public static boolean SearchCategory(AppContext context){
        String category = context.ReadString("Enter a Category: ");

        var events = context.Search(SearchCriteria.CATEGORY, category);

        if (events.length == 0){
            context.printLine("No results found for : " + category);
            return false;
        }

        for (var event :events){
            context.printLine(event.toString());
        }

        return true;
    }

    public static boolean Exit(AppContext context){
        context.printLine("Returning to Main Menu");
        context.SwitchMenu(new MainMenu());
        return true;
    }
}

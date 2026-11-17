package EventParser.Frontend;

import java.util.List;
import java.util.function.Function;

public class MainMenu implements Menu {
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

    public static boolean ListFunction(AppContext console){
        console.printLine("List Option Function running");
        return true;
    }

    public static boolean SelectFunction(AppContext console){
        console.printLine("Select Option Function running");
        return true;
    }

    public static boolean SearchFunction(AppContext console){
        console.printLine("Search Option Function running");
        return true;
    }

    public static boolean ExitFunction(AppContext console){
        console.printLine("Exit Option Function running");
        console.StopApp();
        return true;
    }



}

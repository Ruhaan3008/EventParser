package EventParser.Frontend;

import java.util.function.Function;

//supposed to represent menus
//like the main menu, search sub menu
public interface Menu {
    String heading();
    int optionCount();
    String options(int index);
    Function<AppContext, Boolean> optionFunction(int index);
}

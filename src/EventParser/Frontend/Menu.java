package EventParser.Frontend;

import java.util.function.Function;

//supposed to represent menus
//like the main menu, search sub menu
public interface Menu {
    int OptionCount();
    String Options(int index);
    Function<AppContext, Boolean> OptionFunction(int index);
}

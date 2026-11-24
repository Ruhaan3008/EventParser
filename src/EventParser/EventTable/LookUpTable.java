package EventParser.EventTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LookUpTable {
    //index of name is the actual index
    private final List<String> namesMap;

    public LookUpTable(){
        namesMap = new ArrayList<>();
    }

    public int GetIndex(String name){
        String lowerName = name.toLowerCase();
        if (!namesMap.contains(lowerName)){
            namesMap.add(lowerName);
        }

        return namesMap.indexOf(lowerName);
    }

    public String GetName(int index){
        return namesMap.get(index);
    }
}
//premature optimization is bad

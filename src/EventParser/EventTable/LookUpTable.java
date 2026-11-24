package EventParser.EventTable;

import java.util.ArrayList;
import java.util.List;

public class LookUpTable {
    //index of name is the actual index
    private final List<String> namesMap;

    public LookUpTable(){
        namesMap = new ArrayList<>();
    }

    public int getIndex(String name){
        String lowerName = name.toLowerCase();
        if (!namesMap.contains(lowerName)){
            namesMap.add(lowerName);
        }

        return namesMap.indexOf(lowerName);
    }
}
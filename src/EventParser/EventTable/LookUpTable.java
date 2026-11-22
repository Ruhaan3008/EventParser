package EventParser.EventTable;

import java.util.ArrayList;
import java.util.List;

public class LookUpTable {
    //index of name is the actual index
    private final List<String> namesMap;

    public LookUpTable(){
        namesMap = new ArrayList<>();
    }

    public int GetIndex(String name){
        if (!namesMap.contains(name)){
            namesMap.add(name);
        }

        return namesMap.indexOf(name);
    }

    public String GetName(int index){
        return namesMap.get(index);
    }
}
//premature optimization is bad

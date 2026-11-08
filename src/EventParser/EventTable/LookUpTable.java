package EventParser.EventTable;

import java.util.ArrayList;
import java.util.List;

public class LookUpTable {
    //so hash maps are not the way to go
    //i need some way to look either of the pair values...
    //this is not gonna be fun
    //notes at the bottom

    //index of name is the actual index
    private final List<String> namesMap;

    public LookUpTable(){
        namesMap = new ArrayList<String>();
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

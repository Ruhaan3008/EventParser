import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LookUpTable {
    private int indexUsed = 0;

    //so hash maps are not the way to go
    //i need some way to look either of the pair values...
    //this is not gonna be fun
    //notes at the bottom

    //index of name is the actual index
    private List<String> namesMap;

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

//maybe an array list and then doing binary search??
//I cant think of any other more elegant way

//so first you start by generating the LUT with all the values
//meaning we have make key value pairs of name and index
//everything gets a temp index

//then after generation lock the LUT
//sort the array list with name values
//then assign a final index so that it stays sorted with the name values
//then reassign the temp index to the new index in all the events

//this is incredibly tedious


//another idea is to make an array list
// and liner search, works for countries but not categories

//another idea store all the event ids with that name value
//memory intensive

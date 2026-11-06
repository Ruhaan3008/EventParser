import java.util.HashMap;

public class LookUpTable {
    private int indexUsed = 0;
    private HashMap<Integer, String> namesMap;

    public LookUpTable(){
        namesMap = new HashMap<>();
    }

    //this slow and used when generating the LUT
    //but getting the index during any search will be much faster;
    public int GetIndex(String name){
        if (!namesMap.containsValue(name)){
            namesMap.put(indexUsed, name);
            indexUsed++;
            return indexUsed - 1;
        }
        for (var entry: namesMap.entrySet()){
            if (entry.getValue().equals(name)){
                return entry.getKey();
            }
        }
        //this case should not reach
        //but this required for java to compile
        return -1;
    }

    public String GetName(int index){
        return namesMap.get(index);
    }
}

//this is to avoid using magic numbers
//this does not transform the data in any way
//just makes it easier to get the necessary field
public class RawTokens{
    String id;
    String date;
    String name; //called as event int eh project spec uml
    String category;
    String place;
    String region;
    String country;
    String character;
    String characterRole;
    String startYear;
    String endYear;

    public RawTokens(String[] parsed){
        id = parsed[0];
        date = parsed[1];
        name = parsed[2];
        category = parsed[3];
        place = parsed[4];
        region = parsed[5];
        country = parsed[6];
        character = parsed[7];
        characterRole = parsed[8];
        startYear = parsed[9];
        endYear = parsed[10];
    }
}

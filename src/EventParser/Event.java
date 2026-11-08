package EventParser;

//this is to avoid using magic numbers
//this does not transform the data in any way
//just makes it easier to get the necessary field
public class Event {
    public String id;
    public String date;
    public String name; //called as event int eh project spec uml
    public String category;
    public String place;
    public String region;
    public String country;
    public String character;
    public String characterRole;
    public String startYear;
    public String endYear;

    public static final int HEADING_PRINT_ALIGNMENT = 20;

    public Event(String[] parsed){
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

    @Override
    public String toString(){
        return this.toString(false);
    }

    public String toString(boolean includeID){
        StringBuilder result = new StringBuilder();

        if (includeID) {
            AddHeading(result, "ID:");
            AddContent(result, id);
        }

        AddHeading(result, "Date:");
        AddContent(result, date);

        AddHeading(result, "Event Name:");
        AddContent(result, name);

        AddHeading(result, "Category:");
        AddContent(result, category);

        AddHeading(result, "Place:");
        AddContent(result, place);

        AddHeading(result, "Region:");
        AddContent(result, region);

        AddHeading(result, "Country:");
        AddContent(result, country);

        AddHeading(result, "Character:");
        AddContent(result, character);

        AddHeading(result, "Character Role:");
        AddContent(result, characterRole);

        AddHeading(result, "Start Year:");
        AddContent(result, startYear);

        AddHeading(result, "End Year:");
        AddContent(result, endYear);
        return result.toString();
    }

    private void AddHeading(StringBuilder builder, String heading){
        builder.append(heading);

        int padding = HEADING_PRINT_ALIGNMENT - heading.length();
        if (padding < 0){ return; }

        //found out about this amazing func called repeat
        builder.append(" ".repeat(padding));
    }
    private void AddContent(StringBuilder builder, String content){
        builder.append(content).append('\n');
    }
}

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

    public static final int GENERIC_HEADING_PRINT_ALIGNMENT = 20;
    public static final int SUMMARY_ALIGNMENT = 20;

    public static final int TABLE_YEAR_ALIGNMENT = 5;
    public static final int TABLE_ID_ALIGNMENT = 10;
    public static final int TABLE_NAME_ALIGNMENT = 60;
    public static final int TABLE_REGION_ALIGNMENT = 20;

    public static final int SEARCH_COUNTRY_NAME_ALIGNMENT = 20;
    public static final int SEARCH_COUNTRY_COUNT_ALIGNMENT = 15;
    public static final int SEARCH_COUNTRY_DETAILS_ALIGNMENT = 70;

    public static final int SEARCH_CATEGORY_NAME_ALIGNMENT = 20;
    public static final int SEARCH_CATEGORY_EVENT_ALIGNMENT = 20;
    public static final int SEARCH_CATEGORY_CHARACTER_ALIGNMENT = 70;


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
        return this.toStringGeneric(false);
    }

    public String toString (EventPrintFormat format){
        switch (format){
            case GENERIC:
                return toString();

            case GENERIC_WITH_ID:
                return toStringGeneric(true);

            case TABLE:
                return toStringTable();

            case SUMMARY:
                return toStringSummary();

            case COUNTRY_SEARCH:
                return toStringCountrySearch(false, 0);

            case CATEGORY_SEARCH:
                return toStringCategorySearch(false);
        }

        return "";
    }

    public String toStringGeneric(boolean includeID){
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

        int padding = GENERIC_HEADING_PRINT_ALIGNMENT - heading.length();
        if (padding < 0){ return; }

        //found out about this amazing func called repeat
        builder.append(" ".repeat(padding));
    }
    private void AddContent(StringBuilder builder, String content){
        builder.append(content).append('\n');
    }

    public String toStringSummary(){
        StringBuilder builder;

        builder = new StringBuilder(" ".repeat(SUMMARY_ALIGNMENT));
        builder.append(name).append("\n");

        builder.append(" ".repeat(SUMMARY_ALIGNMENT));
        builder.append("Category: ").append(category).append("\n");

        builder.append(" ".repeat(SUMMARY_ALIGNMENT));
        builder.append("Place: ");
        builder.append(place).append(", ").append(region).append(", ").append(country);


        builder.append(" ".repeat(SUMMARY_ALIGNMENT));
        builder.append("Character: ").append(character);

        return builder.toString();
    }

    public static String toStringTableHeading(){
        StringBuilder builder= new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, "Year", TABLE_YEAR_ALIGNMENT);

        AddWithPadding(builder, "Event ID", TABLE_ID_ALIGNMENT);

        AddWithPadding(builder, "Event", TABLE_NAME_ALIGNMENT);

        AddWithPadding(builder, "Region", TABLE_REGION_ALIGNMENT);

        return builder.toString();
    }

    public String toStringTable(){
        StringBuilder builder= new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, startYear, TABLE_YEAR_ALIGNMENT);

        AddWithPadding(builder, id, TABLE_ID_ALIGNMENT);

        AddWithPadding(builder, name, TABLE_NAME_ALIGNMENT);

        AddWithPadding(builder, region, TABLE_REGION_ALIGNMENT);

        return builder.toString();
    }

    public static String toStringCountrySearchHeading(){
        StringBuilder builder = new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, "Country", SEARCH_COUNTRY_NAME_ALIGNMENT);

        AddWithPadding(builder, "No of Events", SEARCH_COUNTRY_COUNT_ALIGNMENT);

        AddWithPadding(builder, "Details", SEARCH_COUNTRY_DETAILS_ALIGNMENT);

        return builder.toString();
    }

    public String toStringCountrySearch(boolean includeCountry, int count){
        StringBuilder builder = new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, includeCountry? country : "", SEARCH_COUNTRY_NAME_ALIGNMENT);

        String countStr = String.valueOf(count);
        AddWithPadding(builder, count > 0?countStr : "", SEARCH_COUNTRY_COUNT_ALIGNMENT);

        StringBuilder details = new StringBuilder(startYear);
        details.append(", ID: ").append(id);
        details.append(", ").append(name);

        AddWithPadding(builder, details.toString(), SEARCH_COUNTRY_DETAILS_ALIGNMENT);

        return builder.toString();
    }

    public static String toStringCategorySearchHeading(){
        StringBuilder builder = new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, "Category", SEARCH_CATEGORY_NAME_ALIGNMENT);

        AddWithPadding(builder, "Event", SEARCH_CATEGORY_EVENT_ALIGNMENT);

        AddWithPadding(builder, "Character and Role", SEARCH_CATEGORY_CHARACTER_ALIGNMENT);

        return builder.toString();
    }

    public String toStringCategorySearch(boolean includeCategory){
        StringBuilder builder = new StringBuilder();
        builder.append("|");

        AddWithPadding(builder, includeCategory? category : "", SEARCH_CATEGORY_NAME_ALIGNMENT);

        StringBuilder eventDetails = new StringBuilder();
        eventDetails.append(id);
        eventDetails.append(" (").append(startYear).append(")");

        AddWithPadding(builder, eventDetails.toString(), SEARCH_CATEGORY_EVENT_ALIGNMENT);

        StringBuilder characterAndRole = new StringBuilder();
        characterAndRole.append(character).append(", ");
        characterAndRole.append(characterRole);

        AddWithPadding(builder, characterAndRole.toString(), SEARCH_CATEGORY_CHARACTER_ALIGNMENT);

        return builder.toString();
    }

    private static void AddWithPadding(StringBuilder builder, String content, int padding){
        builder.append(content);

        int additionalPadding = padding - content.length();
        if (additionalPadding < 0){ return; }

        builder.append(" ".repeat(additionalPadding));
        builder.append("|");
    }
}

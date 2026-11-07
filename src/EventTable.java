//meant to be optimized look up table to the events

import java.util.ArrayList;
import java.util.List;

//requirements:
//Search by specific year
//search between a start and end year
//search by country
//search by category
public class EventTable {
    private LookUpTable countryLUT = new LookUpTable();
    private LookUpTable categoryLUT = new LookUpTable();

    private List<Event> events = new ArrayList<Event>();

    public void AddEvents(RawTokens[] rawTokenList){
        for (RawTokens rawTokens : rawTokenList){
            this.AddEvent(rawTokens);
        }

        for (var event : events){
            String country = countryLUT.GetName(event.country);
            String category = categoryLUT.GetName(event.category);
            System.out.println(event.getString(category, country));
        }
    }

    public void AddEvent(RawTokens tokens){
        Event event = new Event();

        event.id = StringToInt(tokens.id);
        event.date = tokens.date;
        event.name = tokens.name;
        event.category = categoryLUT.GetIndex(tokens.category);
        event.place = tokens.place;
        event.region = tokens.region;
        event.country = countryLUT.GetIndex(tokens.country);
        event.character = tokens.character;
        event.characterRole = tokens.characterRole;
        event.startYear = StringToInt(tokens.startYear);
        event.endYear = StringToInt(tokens.endYear);

        events.add(event);
    }

    private static int StringToInt(String number){
        return Integer.parseInt(number);
    }

    //internal class, do not expose
    private static class Event{
        int id;
        String date;
        String name; //called as event int eh project spec uml
        int category;
        String place;
        String region;
        int country;
        String character;
        String characterRole;
        int startYear;
        int endYear;

        public String getString(String t_category, String t_country){
            return
                    "ID: " + id + "\n" +
                    "Date: " + date + "\n" +
                    "Event Name: " + name + "\n" +
                    "Category: " + t_category + "\n" +
                    "Place: " + place + "\n" +
                    "Region: " + region + "\n" +
                    "Country: " + t_country + "\n" +
                    "Character: " + character + "\n" +
                    "Character Role: " + characterRole + "\n" +
                    "Start Year: " + startYear + "\n" +
                    "End Year: " + endYear
                    ;
        }
    }
}

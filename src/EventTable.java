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


        int startYear = StringToInt(tokens.startYear);
        int endYear = StringToInt(tokens.endYear);

        event.timeSpan = new YearSpan(startYear, endYear);

        events.add(event);
    }

    //private because this would require exposing event class
    private String GetEventString(Event event){
        String country = countryLUT.GetName(event.country);
        String category = categoryLUT.GetName(event.category);
        return event.getString(category, country);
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
        YearSpan timeSpan;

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
                    "Start Year: " + timeSpan.startYear + "\n" +
                    "End Year: " + timeSpan.endYear
                    ;
        }
    }

    //object is like void* from c/cpp
    //returns event string
    public String Search (SearchCriteria criteria, Object toSearch){
        Event event = new Event();
        switch(criteria){
            case YEAR:
                int year = (Integer) toSearch;
                break;

            case YEAR_SPAN:
                YearSpan timeSpan = (YearSpan) toSearch;
                break;

            case COUNTRY:
                String country = (String) toSearch;
                break;

            case CATEGORY:
                String category = (String) toSearch;
                System.out.println();
                break;
        }

        return this.GetEventString(event);
    }

}

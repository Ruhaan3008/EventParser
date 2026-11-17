package EventParser.EventTable;
//meant to be optimized look up table to the events

import EventParser.Event;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//requirements:
//Search by specific year : done
//search between a start and end year : done
//search by country : done
//search by category : done
public class EventTable {
    //optimizes string compares for country and category into int compares
    private LookUpTable countryLUT = new LookUpTable();
    private LookUpTable categoryLUT = new LookUpTable();

    private List<SearchEvent> searchEvents = new ArrayList<SearchEvent>();
    private List<Event> events = new ArrayList<>();

    public void AddEvents(Event[] rawTokenList){
        for (Event event : rawTokenList){
            this.AddEvent(event);
        }
    }

    public void AddEvent(Event tokens){
        SearchEvent event = new SearchEvent();

        event.id = StringToInt(tokens.id);

        event.category = categoryLUT.GetIndex(tokens.category);
        event.country = countryLUT.GetIndex(tokens.country);

        int startYear = StringToInt(tokens.startYear);
        int endYear = StringToInt(tokens.endYear);

        event.timeSpan = new YearSpan(startYear, endYear);

        searchEvents.add(event);
        events.add(tokens);
    }

    //private because this would require exposing event class
    private String GetEventString(SearchEvent searchEvent){
        int id = searchEvent.id;
        String isStr = "" + id;
        for (Event event : events){
            if (Objects.equals(event.id, isStr)){
                return event.toString();
            }
        }
        return "";
    }

    private Event GetEvent(SearchEvent searchEvent){
        int id = searchEvent.id;
        String isStr = "" + id;
        for (Event event : events){
            if (Objects.equals(event.id, isStr)){
                return event;
            }
        }
        return null;
    }

    private static int StringToInt(String number){
        return Integer.parseInt(number);
    }

    //object is like void* from c/cpp
    //returns event string
    public Event[] Search (SearchCriteria criteria, Object toSearch){
        SearchEvent[] matches = null;
        switch(criteria){
            case YEAR:
                int year = (Integer) toSearch;
                matches = SearchYear(year);
                break;

            case YEAR_SPAN:
                YearSpan timeSpan = (YearSpan) toSearch;
                matches = SearchYearSpan(timeSpan);
                break;

            case COUNTRY:
                String country = (String) toSearch;
                matches = SearchCountry(country);
                break;

            case CATEGORY:
                String category = (String) toSearch;
                matches = SearchCategory(category);
                break;
        }

        if (matches == null){
            return new Event[0];
        }

        Event[] results = new Event[matches.length];

        for (int i = 0; i < results.length; i++ ){
            results[i] = GetEvent(matches[i]);
        }

        return results;
    }

    private SearchEvent[] SearchYear(int year){
        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (!event.timeSpan.YearInYearSpan(year)){
                continue;
            }

            matches.add(event);
        }

        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] SearchYearSpan(YearSpan yearSpan){
        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (!event.timeSpan.InYearSpan(yearSpan)){
                continue;
            }
            matches.add(event);
        }
        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] SearchCountry(String country){
        int index = countryLUT.GetIndex(country);

        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (event.country != index){
                continue;
            }

            matches.add(event);
        }

        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] SearchCategory(String category){
        int index = categoryLUT.GetIndex(category);

        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (event.category != index){
                continue;
            }

            matches.add(event);
        }

        return matches.toArray(new SearchEvent[0]);
    }

    //internal class, do not expose
    //optimized for searching
    private static class SearchEvent {
        int id;
        int category;
        int country;
        YearSpan timeSpan;
    }
}

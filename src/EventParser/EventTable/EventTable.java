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

    public void addEvents(Event[] rawTokenList){
        for (Event event : rawTokenList){
            this.addEvent(event);
        }
    }

    public void addEvent(Event tokens){
        SearchEvent event = new SearchEvent();

        event.id = stringToInt(tokens.id);

        event.category = categoryLUT.getIndex(tokens.category);
        event.country = countryLUT.getIndex(tokens.country);

        int startYear = stringToInt(tokens.startYear);
        int endYear = stringToInt(tokens.endYear);

        event.timeSpan = new YearSpan(startYear, endYear);

        searchEvents.add(event);
        events.add(tokens);
    }

    private Event getEvent(SearchEvent searchEvent){
        int id = searchEvent.id;
        String isStr = "" + id;
        for (Event event : events){
            if (Objects.equals(event.id, isStr)){
                return event;
            }
        }
        return null;
    }

    private static int stringToInt(String number){
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Expected Number. " + number);
        }
    }

    //object is like void* from c/cpp
    //returns event string
    public Event[] search(SearchCriteria criteria, Object toSearch){
        SearchEvent[] matches = null;
        switch(criteria){
            case YEAR:
                int year = (Integer) toSearch;
                matches = searchYear(year);
                break;

            case YEAR_SPAN:
                YearSpan timeSpan = (YearSpan) toSearch;
                matches = searchYearSpan(timeSpan);
                break;

            case COUNTRY:
                String country = (String) toSearch;
                matches = searchCountry(country);
                break;

            case CATEGORY:
                String category = (String) toSearch;
                matches = searchCategory(category);
                break;
        }

        if (matches == null){
            return new Event[0];
        }

        Event[] results = new Event[matches.length];

        for (int i = 0; i < results.length; i++ ){
            results[i] = getEvent(matches[i]);
        }

        return results;
    }

    private SearchEvent[] searchYear(int year){
        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (!event.timeSpan.yearInYearSpan(year)){
                continue;
            }

            matches.add(event);
        }

        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] searchYearSpan(YearSpan yearSpan){
        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (!event.timeSpan.inYearSpan(yearSpan)){
                continue;
            }
            matches.add(event);
        }
        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] searchCountry(String country){
        int index = countryLUT.getIndex(country);

        List<SearchEvent> matches = new ArrayList<>();

        for (SearchEvent event : searchEvents){
            if (event.country != index){
                continue;
            }

            matches.add(event);
        }

        return matches.toArray(new SearchEvent[0]);
    }

    private SearchEvent[] searchCategory(String category){
        int index = categoryLUT.getIndex(category);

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

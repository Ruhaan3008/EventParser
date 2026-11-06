//meant to be optimized look up table to the events

//requirements:
//Search by specific year
//search between a start and end year
//search by country
//search by
public class EventTable {
    private LookUpTable countryLUT;
    private LookUpTable categoryLUT;

    public class Event{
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

        public Event(String[] tokens){
            return;
        }

        @Override
        public String toString(){ return ""; }
    }
}

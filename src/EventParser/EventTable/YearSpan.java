package EventParser.EventTable;

public class YearSpan {
    public int startYear;
    public int endYear;

    public YearSpan(int startYear, int endYear){
        //the values are flipped
        //for cases like start is 2015 but end is 1987
        if (startYear > endYear){
            this.startYear = endYear;
            this.endYear = startYear;
            return;
        }
        this.startYear = startYear;
        this.endYear = endYear;
    }

    //check if the year is year span
    public boolean YearInYearSpan(int year){
        return (year >= startYear) && (year <= endYear);
    }

    public boolean InYearSpan(YearSpan yearSpan){
        return (yearSpan.startYear <= startYear) && (yearSpan.endYear >= endYear);
    }
}

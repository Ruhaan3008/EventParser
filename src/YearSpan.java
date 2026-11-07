public class YearSpan {
    int startYear;
    int endYear;

    public YearSpan(int startYear, int endYear){
        this.startYear = startYear;
        this.endYear = endYear;
    }

    public boolean InYearSpan(int year){
        boolean startCheck = year >= startYear;
        boolean endCheck = year <= endYear;
        boolean main = (year >= startYear) && (year <= endYear);
        return (year >= startYear) && (year <= endYear);
    }
}

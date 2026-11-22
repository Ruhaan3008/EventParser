package EventParser.Frontend;

import EventParser.Event;
import EventParser.EventTable.EventTable;
import EventParser.EventTable.SearchCriteria;

//like unity's scriptable render pipeline context
//seriously over-engineered
//intellij is being a cry baby about spelling man
//so annoying even for "-", I hate that it forces proper grammar
public class AppContext {
    private App app;

    private Console console;
    private EventTable searchTable;

    public AppContext(App app, Console console, EventTable eventTable){
        this.app = app;
        this.console = console;
        searchTable = eventTable;
    }

    public int ReadInt(String prompt){
        return console.readInt(prompt);
    }
    public String ReadString(String prompt){ return console.readString(prompt);}

    public void printLine(String out){
        console.printLine(out);
    }

    public void printLine(){
        console.printLine();
    }

    public void print(String out){
        console.print(out);
    }

    public Event[] Search(SearchCriteria criteria, Object toSearch){return searchTable.Search(criteria, toSearch);}

    public void SwitchMenu(Menu menu){ app.SwitchMenu(menu);}

    public void StopApp(){
        app.ShouldRun = false;
    }
}

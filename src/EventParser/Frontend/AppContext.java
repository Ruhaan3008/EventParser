package EventParser.Frontend;

//like unity's scriptable render pipeline context
//seriously over-engineered
//intellij is being a cry baby about spelling man
//so annoying even for "-", I hate that it forces proper grammar
public class AppContext {
    private App app;

    private Console console;

    public AppContext(App app, Console console){
        this.app = app;
        this.console = console;
    }

    public int ReadInt(String prompt){
        return console.readInt(prompt);
    }

    public void printLine(String out){
        console.printLine(out);
    }

    public void print(String out){
        console.print(out);
    }

    public void StopApp(){
        app.ShouldRun = false;
    }
}

package EventParser.Parser;

import EventParser.Event;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Parser {
    public static final int EXPECTED_FIELD_COUNT = 11;
    private final String filePath;

    private List<Event> eventList;

    public Parser(String path){
        filePath = path;
        eventList = new ArrayList<>();
    }

    public Event[] GetTokenList(){
        return eventList.toArray(new Event[0]);
    }

     public void Parse() throws ParseException, FileNotFoundException {
        Scanner file;
        try {
            file = new Scanner(new File(filePath));
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException(filePath);
        }
        while(file.hasNextLine()){
            String line = file.nextLine();
            Event tokens = Tokenize(line);

            eventList.add(tokens);
        }
     }

    private static Event Tokenize(String line) throws ParseException{
        String[] tokens = new String[EXPECTED_FIELD_COUNT];

        char[] charArray = line.toCharArray();
        StringBuilder buff = new StringBuilder();
        int i = 0;
        for (char c : charArray){
            if (i >= EXPECTED_FIELD_COUNT){
                throw new ParseException(line, i);
            }

            if (c == '|') {
                tokens[i] = buff.toString();
                buff = new StringBuilder();
                i++;
                continue;
            }

            buff.append(c);
        }

        if (i != EXPECTED_FIELD_COUNT - 1){
            //this seemed like the most relevant exception
            //just scrolled through the intellij autofill and found this
            throw new ParseException(line, i);
        }

        tokens[i] = buff.toString();
        return new Event(tokens);
    }
}

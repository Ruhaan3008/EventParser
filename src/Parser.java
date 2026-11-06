import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.IllegalFormatWidthException;
import java.util.List;
import java.util.Scanner;

public class Parser {
    public static final int EXPECTED_FIELD_COUNT = 11;
    private final String filePath;

    private List<RawTokens> rawTokensList;

    public Parser(String path){
        filePath = path;
        rawTokensList = new ArrayList<>();
    }

    public RawTokens[] GetTokenList(){
        return rawTokensList.toArray(new RawTokens[0]);
    }

     public void Parse() throws ParseException{
        System.out.println(filePath);
        Scanner file;
        try {
            file = new Scanner(new File(filePath));
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
            return;
        }
        while(file.hasNextLine()){
            String line = file.nextLine();
            RawTokens tokens = Tokenize(line);

            rawTokensList.add(tokens);
        }
     }

    private static RawTokens Tokenize(String line) throws ParseException{
        String[] tokens = new String[EXPECTED_FIELD_COUNT];

        char[] charArray = line.toCharArray();
        String buff = "";
        int i = 0;
        for (char c : charArray){
            if (i >= EXPECTED_FIELD_COUNT){
                System.out.println("Token loop i exceeded: " + i);
            }

            if (c == '|') {
                tokens[i] = buff;
                buff = "";
                i++;
                continue;
            }

            buff += c;
        }

        tokens[i] = buff;

        if (i != EXPECTED_FIELD_COUNT - 1){
            //this seemed like the most relevant exception
            //just scrolled through the intellij autofill and found this
            throw new ParseException(line, i);
        }

        return new RawTokens(tokens);
    }
}

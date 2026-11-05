import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Parser {
    private final String filePath;
    public Parser(String path){
        filePath = path;
    }

     void Parse(){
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
            System.out.println(line);
        }
     }
}

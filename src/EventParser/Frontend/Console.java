package EventParser.Frontend;

import java.util.Scanner;

//Abstraction layer for input and output to the console
//Copied from task 1
public class Console {
    private Scanner scanner;
    
    public Console(){
        scanner = new Scanner(System.in);
    }
    
    public int readInt(String prompt){
        this.print(prompt);
        boolean isValidInput = false;
        
        int input = 0;
        
        while(!isValidInput){
            try{
                input = scanner.nextInt();
                //prevents bugs in read str func
                //don't even ask
                scanner.nextLine();
                isValidInput = true;
            }
            catch(Exception e){
                this.printLine("Invalid!! You need to enter a whole number.");
                this.printLine(prompt);
                scanner.next();
            }
        }
        
        return input;
    }

    public String readString(String prompt){
        this.print(prompt);
        boolean isValidInput = false;

        String input = scanner.nextLine();

        /*
        while(!isValidInput){
            try{
                input = scanner.nextLine();
                isValidInput = true;
            }
            catch(Exception e){
                this.printLine("Invalid!! You need to enter a word.");
                this.printLine(prompt);
                scanner.next();
            }
        }*/

        return input.trim();
    }

    public void printLine(String message){
        System.out.println(message);
    }

    //blank line
    public void printLine(){
        System.out.println();
    }

    public void print(String message){
        System.out.print(message);
    }
}

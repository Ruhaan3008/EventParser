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
                isValidInput = true;
            }
            catch(Exception e){
                this.print("Invalid!! You need to enter a whole number.");
                this.printLine(prompt);
                scanner.next();
            }
        }
        
        return input;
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

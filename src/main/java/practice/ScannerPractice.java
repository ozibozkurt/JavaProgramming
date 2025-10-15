package practice;

import java.util.Scanner;

public class ScannerPractice {
    public static void main(String[] args) {

        /*
        import java.util.Scanner
        keyword  package   class

        Scanner keyboard = new Scanner(System.in);
        nextInt()==>returns input as an int
        nextDouble()==> as a double
        nextBoolean()==>as a boolean
        next()==> return input as a string, reads the input only until a space
        nextLine()==> return input as a String, reads the entire input until the new line(press enter)


         */

        //ask the user to enter an integer number
        //ask the user to enter a decimal number
        //ask user to enter a word

        Scanner input = new Scanner(System.in);
        //System.out.println("Enter an integer number");
//        int num1 = input.nextInt();
//
//        System.out.println("Enter a decimal number: ");
//        double num2 = input.nextDouble();
//
//        System.out.println("Enter a word");
//        String str = input.next(); // only read until space
//
//        System.out.println("num1: " + num1);
//        System.out.println("num2 :" + num2);
//        System.out.println("str: " + str);
//
//        System.out.println("Enter your firs sentence"); //I love java
//        String firstSentence = input.next();
//
//        System.out.println("Enter your second sentence");
//        String secondSentence = input.next();
//
//        System.out.println("First Sentence : " + firstSentence); //I
//        System.out.println("Second Sentence: " + secondSentence); //love because we use next() method


//        System.out.println("Enter your firs sentence"); //I love java
//        String firstSentence2 = input.nextLine();
//
//        System.out.println("Enter your second sentence");
//        String secondSentence2 = input.nextLine(); //if we wanna get sentence or name with space we must use nextLine(). because it will take all sentence not until first space
//
//        System.out.println("First Sentence : " + firstSentence2);
//        System.out.println("Second Sentence: " + secondSentence2);

        System.out.println("Enter your score");
        int score = input.nextInt();//78Enter  after nextInt() we should use nextLine()

        input.nextLine();
        System.out.println("Enter your full name"); //oguzhan bozkurt
        String fullName = input.nextLine();



        System.out.println("Your score : " + score);
        System.out.println("Full name : " + fullName);











    }
}

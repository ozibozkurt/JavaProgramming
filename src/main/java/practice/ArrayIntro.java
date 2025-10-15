package practice;

import java.util.Arrays;

public class ArrayIntro {
    public static void main(String[] args) {
        /*
        Array
        .Special type of variable
        .Hold multiply values of the same data type
        .Size is fixed// you can not increase or decrease
        . Supports both primitives or non primitives
        .every element has index numbers

        Declaring arrays
        there are 2 ways to declare one dimensional arrays
        1. specify the type, and then specify square brackets [] and finally array variable name
        int[] scores;
        String[] names;
        Student[] students;
        2. specify the type, and then specify the array variable name which is followed by square brackets [].
        int scores[];
        String names[];
        Student students[];

        Instantiating arrays
        1.Declare and instantiate in separate statements
        int[] scores;
        scores = new int[4];

        2. Declare and instantiate in single statements
        int[] scores = new int[4];
        String[] names = new String[5];

        Accessing array elements
        .elements of an array can by accessed by using the square brackets[].
        .Index number needs to be provided.
        .index starts from zero.

        Assigning values to array element
        numbers[0]=20;
        numbers[3]=30;
        -    -    -    -    -    -
        20             30

        .Like regular variables, java also allows you to initialize an arrays elements when you create the array
        int[] myList = {1,2,3,4,5};

         */
        //1. create a variable named numbers that can have 5 integers
        int[] numbers = new int[5];//index: 0-4
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        //numbers[5] = 50;//ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5

        //create a variable named colors that has: yellow, red, white, blue, green, black

        String[] colors = {"Yellow", "Red", "White", "Blue", "Green", "Black"};

        System.out.println(colors.length);
        System.out.println(Arrays.toString(colors));









        System.out.println(Arrays.toString(numbers));//for sout we have to convert to string method otherwise we will get hashcode
        System.out.println();









    }
}

package practice;

public class ForEachLoop {
    public static void main(String[] args) {
        /*
        Used to access each successive value of a data structure
        there must be a data structure (Array, or Collection or Map) to use for each loop
        Iteration times and orders are fixed
        Does not hava index numbers

        for(dataType variableName : dataStructure){
        //statement
        }

        int[] numbers = {3, 6, 9};
        for(int each : numbers) {
        sout(each);
        }
        //data type must match with the successive values of the data structure


         */

        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80};

        for (int each : numbers){
            System.out.println(each);
        }

        String[]  fruits = {"Orange", "Banana", "Apple", "Strawberry", "Lemon", "Grape"};
        for (String fruit : fruits) {
            System.out.println(fruit);

        }










    }
}

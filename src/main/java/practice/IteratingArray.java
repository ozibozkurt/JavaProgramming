package practice;

public class IteratingArray {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80};//what if we have to much variable in the array==>numbers.length-1
        //indexes:        0   1   2   3   4

//        System.out.println(numbers[0]);
//        System.out.println(numbers[1]);
//        System.out.println(numbers[2]);
//        System.out.println(numbers[3]);
//        System.out.println(numbers[4]);


        for(int i = 0; i <=4; i++){
            System.out.println(numbers[i]);
        }

        for(int i = 0; i <=numbers.length-1; i++){
            System.out.println(numbers[i]);
        }

        for(int i = numbers.length-1; i>=0; i--){
            System.out.println(numbers[i]);
        }
        System.out.println("-------------------------");

        String[]  fruits = {"Orange", "Banana", "Apple", "Strawberry", "Lemon", "Grape"};
        //indexes:             0          1         2           3          4        5

        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]);
        }  //first write array name after that put dot and choose fori, it will give automatically elements of array

        System.out.println("----------------------");

        for (int i = fruits.length - 1; i >= 0; i--) {
            System.out.println(fruits[i]);
        }








    }
}

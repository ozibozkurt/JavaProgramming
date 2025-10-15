package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CollectionsUtility {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.addAll(Arrays.asList(100, 200, 50, 150,10,20,30,40,50,60,70));

        Collections.sort(numbers);
        System.out.println(numbers);


        Integer max = Collections.max(numbers);
        System.out.println(max);

        Integer min = Collections.min(numbers);
        System.out.println(min);


        Collections.reverse(numbers);
        System.out.println(numbers);

        Collections.swap(numbers, 1, 2);
        System.out.println(numbers);

        Collections.swap(numbers, 0, numbers.size()-1);
        System.out.println(numbers);

        numbers.addAll(Arrays.asList(50,50,50));

        Integer count = Collections.frequency(numbers, 50);
        System.out.println(count);





        /*
        Collections: Utility class of the collection.
        presented in "java.util" package

        methods:
        /sort(list): sorts the list in ascending order
        //max(list): returns the max number
        //min(list): returns the min number
        //reverse(list): reverses the list
        //swap(list, index1, index2): swaps the elements at the given indexes
        //frequency(list, element): returns the frequency of the element from the list


         */






    }
}

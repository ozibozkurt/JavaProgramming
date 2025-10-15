package practice;
import java.util.Arrays;

public class ArraysUtility {
    public static void main(String[] args) {
        /*
        Arrays class: presented in "Java.util" package
        methods:
        toString()
        sort()
        equals()
        copyOf()
        copyOfRange()



         */
        //toString(): converts array object to string, returns String for print out
        String[] names = {"John","Smith","Shay","Breanna","Josh"};
        System.out.println(Arrays.toString(names));

        //sort():sorts the array in ascending order//smallers to largers
        int[] numbers = {5,1,3,4,2,0};
        System.out.println(Arrays.toString(numbers));
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));


        //equal(): compares two array objects if they have same elements in same order
        char[] arr = {'a', 'b', 'c'};
        char[] arr2 = {'a', 'b', 'c'};

        System.out.println(arr==arr2);
        System.out.println(Arrays.equals(arr, arr2));

        //copyOf(array, newLength): copies the specified array elements and sets new length, return new array
        int[] scores = {45,55,65,75,87};
        int[] scores2 = Arrays.copyOf(scores, 8); // 45,55,65,75,85,0,0,0,//newLength can be less i mean 3 so it will copy of first 3 element of array like 45,55,65

        System.out.println(Arrays.toString(scores2));


        //copyOfRange(array, begIndex, endIndex): copies the specific range of the array, returns new array
        char[] elements = {'A', 'B', 'C', 'D', 'E', 'F'};
        //index:            0    1    2    3     4   5

        char[] someElements = Arrays.copyOfRange(elements, 1, 4);//B,C,D
        System.out.println(Arrays.toString(someElements));


















    }
}

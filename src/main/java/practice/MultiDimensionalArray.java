package practice;

import java.util.Arrays;

public class MultiDimensionalArray {
    public static void main(String[] args) {
        /*
        An array of arrays
        a special variable thats used as a container of arrays
        dimensions of the array can be 2,3,4 ... n dimensions
        the N dimensional array is a container for (N-1) dimensional arrays

        int [][] array2D = new int[3][];

       N dimensional array contains (n-1) dimensional array
       int [][] array2D = { {1,2}, {3,4,5}, {6,7,8,9} };
                            array    array      array
                                                        0 1    0 1 2    0 1 2 3
       int []             []               array2D = { {1,2}, {3,4,5}, {6,7,8,9} };
           Indexes        indexes of                    0       1           2
           ID             elements
           arrays

                ============================> array2D[0]======>{1,2}
                ============================> array2D[2][1]=========> 7

         */
        int[] arr1 = {10,20,30};
        int[] arr2 = {40,50};
        int[] arr3 = {60,70,80,90};

//        int[][] arr2D = new int[3][];
//        arr2D[0] = arr1;
//        arr2D[1] = arr2;
//        arr2D[2] = arr3;
                        //     0        1           2
        int[][] arr2D = {{10,20,30}, {40,50}, {60,70,80,90} };
        System.out.println(Arrays.deepToString(arr2D)); //not toString method, we must use deepToString method for the console for dimensional array

        //{40,50}
        System.out.println(Arrays.toString(arr2D[1]));// we typed 1 because index starts from zero

        //80
        System.out.println(arr2D[2][2]);


        /*
        group1 = {"Ahmed", "Jimmy"};
        group2 = {"Breanna", "Victoria", "Daniel"};
        group3 = {"Natalia", "Aaron", "Christina", "Josh"};

         */
        String[][] groups = {{"Ahmed", "Jimmy"}, {"Breanna", "Victoria", "Daniel"}, {"Natalia", "Aaron", "Christina", "Josh"} };

        System.out.println(Arrays.toString(groups[1]));

        System.out.println(groups[2][0]);
        //System.out.println(groups[2][0]); ==> no need to use anything directly run
        //System.out.println(Arrays.toString(groups[1]));  ===> Arrays.toString() for run
        //System.out.println(Arrays.deepToString(arr2D)) ====> deepToString() for run















    }
}

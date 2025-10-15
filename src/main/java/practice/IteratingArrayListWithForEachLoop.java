package practice;

import java.util.ArrayList;

public class IteratingArrayListWithForEachLoop {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers. add(10);//index 0
        numbers. add(20);//index 1
        numbers. add(30);//index 2
        numbers. add(40);//index 3
        numbers. add(50);//index 4
        numbers. add(60);//index 5  Last index : size() -1


        for (Integer each : numbers){
            System.out.println(each);
        }










    }
}

package practice;

import java.util.ArrayList;

public class IteratingArrayListWithForLoop {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers. add(10);//index 0
        numbers. add(20);//index 1
        numbers. add(30);//index 2
        numbers. add(40);//index 3
        numbers. add(50);//index 4
        numbers. add(60);//index 5  Last index : size() -1

        for (int i = 0; i <numbers.size() ; i++) {
            System.out.println(numbers.get(i));//get() method will bring all elements

        }
        for (int i=numbers.size()-1; i>=0; i--){
            System.out.println(numbers.get(i));
        }
        //short way just type numbers or array name after .for it will give short way. for reverse type forr










    }
}

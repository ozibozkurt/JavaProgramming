package practice;


import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListMethods2 {
    public static void main(String[] args) {

        //contains(element): checks if the ArrayList contains the given element, return type is boolean
        ArrayList<String> groceryList = new ArrayList<>();
        groceryList.add("Banana");
        groceryList.add("Apple");
        groceryList.add("Cheese");
        groceryList.add("Soy Sauce");
        groceryList.add("Salt");
        groceryList.add("Sugar");

        boolean r1 = groceryList.contains("Apple");
        System.out.println(r1);//true
        boolean r21 = groceryList.contains("Eggs");
        System.out.println(r21);//false

        //equals(list): checks if the ArrayList is equal to the given list, return type is boolean
        ArrayList<String > list1 = new ArrayList<>();
        boolean r2 = list1.equals(groceryList);
        System.out.println(r2);//false re is empty


       // isEmpty(): checks if the ArrayList is empty (size is 0), return type is boolean

        boolean r3 = groceryList.isEmpty();//false

        //containsAll(CollectionType): checks if the ArrayList contains all the given collection of values, return type is boolean
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers. add(10);
        numbers. add(20);
        numbers. add(30);
        numbers. add(40);
        numbers. add(50);
        numbers. add(60);

        boolean r4 = numbers.containsAll(Arrays.asList(10,20,30,40));//we should use Arrays.asList for check all elements
        System.out.println(r4);


        //addAll(CollectionType): adds all the given collection of values to the ArrayList
        System.out.println(numbers);
        numbers.addAll(Arrays.asList(70,80,90,95,100));//Arrays.asList to add all we should use it
        System.out.println(numbers);


        //removeAll(CollectionType): removes all the matching values from the ArrayList
        numbers.removeAll(Arrays.asList(10,50,80));//if we have lots of 10, 50 it will delete everythings
        System.out.println(numbers);


        //retainAll(CollectionType): removes all the un-matching values from the ArrayList. (keeps the matching values only)
        numbers.retainAll(Arrays.asList(20,40,70));
        System.out.println(numbers);











    }
}

package practice;
/*
Method Names in Java (Organized in Three Columns):
🧩 Column 1:
- add()
- set()
- indexOf()
- equals()
- addAll()
🛠️ Column 2:
- size()
- remove()
- lastIndexOf()
- isEmpty()
- removeAll()
📦 Column 3:
- get()
- clear()
- contains()
- containsAll()
- retainAll()

 */

import java.util.ArrayList;

public class ArrayListMethods1 {
    public static void main(String[] args) {
        //add(elements) adds the element into the arraylist
        ArrayList<String> groceryList = new ArrayList<>();
        groceryList.add("Banana");
        groceryList.add("Apple");
        groceryList.add("Cheese");
        groceryList.add("Soy Sauce");
        groceryList.add("Salt");
        groceryList.add("Sugar");
        //we can add elements

        System.out.println(groceryList);

        //size(): return the total number of the elements of the arraylist return type int
        int a = groceryList.size();
        System.out.println(a);

        //get(index): returns the element at the given index from the arrayList
        System.out.println(groceryList.get(1));//Apple


        //set(index, newElement): replaces the element of the arrayList at given index to the new element

        groceryList.set(2, "Eggs");
        System.out.println(groceryList);

        //remoze(int index):removes the element at the given index from the Arraylist
        groceryList.remove(3);
        System.out.println(groceryList);

        //remove(object) it will remove first matching, retury  type is boolean
        boolean r1 = groceryList.remove("Apple");
        System.out.println(groceryList);//there is no apple
        System.out.println(r1);//true


        //clear() removes everything
        groceryList.clear();
        System.out.println(groceryList);


        ArrayList<Integer> numbers = new ArrayList<>();
        //indexOf(element): returns the index number of the first matching element from the ArrayList, return type is int
        numbers.add(10);//0
        numbers.add(20);//1
        numbers.add(20);//2
        numbers.add(20);//3
        numbers.add(30);//4
        numbers.add(40);//5
        numbers.add(10);//6

       int b =  numbers.indexOf(20);
        System.out.println(b);


        //lastIndexOf(element): returns the index number of the last matching element from the ArrayList, return type is int
        int c = numbers.lastIndexOf(20);
        System.out.println(c);
        int d = numbers.lastIndexOf(10);
        System.out.println(d);//6











    }
}

package practice;

import java.util.ArrayList;

public class ArrayListIntro {
    public static void main(String[] args) {
        /*
        ArrayList Features:
- Allows us to store objects
- Located in the java.util package
- Size is automatically adjusted (supports add and remove operations)
- Does not support primitive data types directly
📦 Example import statement:
import java.util.ArrayList;

creating an arraylist
ArrayList<DataType> name = new ArrayList<>();
Datatype of the arraylist can not be a primitive type



         */

        ArrayList<Integer> list = new ArrayList<>();
        //collection does not support primitive data type so must use wrapper class
        list.add(10);
        list.add(10);
        list.add(10);

        System.out.println(list); //[10, 10, 10]
        System.out.println(list.size());//3



    }
}

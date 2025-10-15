package practice;

public class GarbageCollection {
    /*
Garbage collection
.JVM periodically runs a process known as the garbage collector, which removes UNREFERENCED OBJECTS from memory//no longer needed
. it is automatically done by the garbage collector(a part of JVM)
How can an object be unreferenced
.By nulling the reference
Dog d = new Dog();
d=null;
. By assigning a reference to another
Dog d1 = new Dog();
Dog d2 = new Dog();
d1=d2;//now the first object referred by d1 is available for garbage collection

     */
    public static void main(String[] args) {

        String str = "Wooden Spoon";
        str = null;
        System.out.println(str);

        System.out.println("------------");


        String  word = "Python";
        word = "Java";
        System.out.println(word);
        //we can do two ways to become a garbage collector, assign null or assigne a new value
        //after that it is automatically eligible for garbage collector










    }
}

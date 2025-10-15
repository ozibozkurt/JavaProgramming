package practice;

public class StaticBlocks {
        /*

  Static Block:

 - A set of instructions that runs only once when the class is loaded
 - Also known as static initialization block

public class Car {
    static {
        // static block
    }
}



         */


    public  static  int a;
    public static String  str;
    public static char ch;

    static { //static block only accept static members, dont accept instance variable
        a=100;
        str = "Java";
        ch = '@';
    }


    //what if we dont have static blocks , we have static main method what will happen
//   int a =100;
//   String str = "Java";
//   char ch = '@';
//
//   //outside of the class we can not print for ex staticblocktest class








}

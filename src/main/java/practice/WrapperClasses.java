package practice;

public class WrapperClasses {
    public static void main(String[] args) {
        /*

- Dedicated classes of eight primitives
- Presented in "java.lang" package
- Used to "wrap" the primitive data type into an object of that class
- Provide the mechanism to convert primitive into object and object into primitive

- byte Byte ,
- short  Short ,
- int  Integer ,
- long  Long ,
- float  Float ,
- double  Double ,
- char  Character ,
- boolean  Boolean

.Autoboxing converts primitive into wrapper class object
.Unboxing converts wrapper class object into primitive



         */
        //Autoboxing
        byte a = 10;
        short b = 20;
        int c = 30;


        Byte x = a;
        Short y = b;
        Integer z = c;


        byte q = x;//==> unboxing


        //parse methods: converting strings to the primitievs,returns primitive
        String str = "123";

        int num1 = Integer.parseInt(str);
        System.out.println(num1);


        //valueOf methods: converting strings to the wrapper class objects, return wrapper class objects

        String str1 = "1.5";
        Double e= Double.valueOf(str1);
        System.out.println(e);








    }
}

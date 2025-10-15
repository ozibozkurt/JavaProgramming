package practice;

public class LogicalOperators {
    public static void main(String[] args) {
        /*
        return boolean(true or false)
        && Logical AND ==>condition should be true true or false false for being true
        || Logical OR
        !  Logical NOT
         */

        boolean result1 = 10>5 && 10>7;
                       // true &&  true ==> true
        System.out.println(result1);

        boolean result2 = 20>15 && 20>25;//false
        boolean result3 = 30>50 && 30>10;//false
        System.out.println(result2);
        System.out.println(result3);

        boolean result4 = 100==200 || 200!=300;//true
        boolean result5 = 1000>900 || 1000<2000;//true
        boolean result6 = 7<0 || 7>15; //false

        System.out.println(result4);
        System.out.println(result5);
        System.out.println(result6);

        boolean result7 = !true; //false
        boolean result8 = !false;//true
        boolean result9 = !(100 ==200); //true
        System.out.println(result7);
        System.out.println(result8);
        System.out.println(result9);



    }
}

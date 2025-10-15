package practice;

public class RelationalOperators {
    public static void main(String[] args) {

        /*
        Greater than >
        Greater than or equal >=
        Less than <
        Less than or equal <=
        Equal ==
        Not equal !=
        return Boolean (true or false)
         */

        boolean result1 = 100>90;
        boolean result2 = 200>300;
        System.out.println(result1);
        System.out.println(result2);

        boolean result3 = 10>=9;
        boolean result4 = 100>=1000;
        System.out.println(result3);
        System.out.println(result4);

        boolean result5 = 5<10;
        boolean result6 = 20<8;
        System.out.println(result5);
        System.out.println(result6);

        boolean result7 = 1000<=2000;
        boolean result8 = 25<=15;
        System.out.println(result7);
        System.out.println(result8);

        boolean result9 = 10==10;
        boolean result10 = 100==200;
        System.out.println(result9);
        System.out.println(result10);

        boolean result11 = 1000 !=2000;
        boolean result12 = 1000 != 1000;
        System.out.println(result11);
        System.out.println(result12);

    }
}

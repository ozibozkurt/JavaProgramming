package practice;

public class PrimitiveDataTypes {

    public static void main(String[] args) {
        //Integer
        byte age = 35; //you cant assign more than 127
        short year = 2000; //you cant assign more than 32.767
        int salary = 100000;
        long miles = 200000000000l; // add "l" at the end of the value
        //only special character _ and $ sign . we can use this characters only.
        short _year$ = 23;
        
        //Decimals: tax, pi
        double tax = 0.26;
        float pi = 3.14f;

        //symbols: @, #
        char ch1 = '@';
        char ch2 = '#';

        System.out.println(age);
        System.out.println(year);
        System.out.println(salary);
        System.out.println(miles);
        System.out.println(tax);
        System.out.println(pi);
        System.out.println(ch1);
        System.out.println(ch2);

        System.out.println("-----------------------");
        boolean result1 = true;
        boolean result2 = false;
        boolean result3 = 5 > 10;
        System.out.println(result3);
        System.out.println("-----------------------");

        int a = 100;
        int b = 200;
        boolean aIsGreterThanB = a > b;
        System.out.println(aIsGreterThanB);



    }
}

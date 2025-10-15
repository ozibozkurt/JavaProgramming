package practice;

public class MethodOverloading {
    public static void main(String[] args) {

        /*
        . Allows us to have more than one method with the same name.
        . Parameters must be different(either the data type or the number of parameters)
        .Improves the code readability and re usability
        .it is easier to remember one method name instead of remembering multiple method names

         */

        int r1 = sum(10, 20);
        int r2 = sum(10, 20, 30);
        int r3 = sum(10, 20, 30, 40);
        int r4 = sum(10, 20, 30, 40, 50);
        double r5 = sum(10.2, 18.4);
        double r6 = sum(12.2, 21.3, 3.5);
        double r7 = sum(12.2, 21.3, 3.5, 52.2);


        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r4 = " + r3);
        System.out.println("r4 = " + r4);
        System.out.println("r5 = " + r5);
        System.out.println("r6 = " + r6);
        System.out.println("r7 = " + r7);



    }

    public static int sum(int a, int b) {
        return a + b;
    }
    public static double sum(double a, double b) {
        return a + b;
    }
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
    public static int sum(int a, int b, int c, int d, int e) {
        return sum(a, b, c, d) + e;// short way
    }
    public static double sum(double a, double b, double c) {
        return a + b + c;
    }
    public static double sum(double a, double b, double c, double d) {
        return a + b + c + d;
    }


}





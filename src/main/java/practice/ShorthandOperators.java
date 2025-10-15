package practice;

public class ShorthandOperators {
    public static void main(String[] args) {

        /*
        Assignment ==> x=y ==> x=y
        Addition Assignment x+=y ==> x=x+y
        Subtraction Assignment x-=y ==> x=x-y
        Multiplication Assignment x*=y ==> x= x*y
        Division Assignment x/=y ==> x= x/y
        Remainder Assignment x%=y ==> x= x%y
         */

        int a = 100;
        a=200;//assign new value 200 to a
        System.out.println(a);//200

        //addition assignment
        int b =200;
        b+=100;//increases the value by 100
        System.out.println(b);//300

        //subtraction assignment
        int c = 200;
        c-=100;
        System.out.println(c);//100 decrases the value by 100

        //multiplication assignment
        int d = 20;
        d*=5;
        System.out.println(d);//100 multiplies the value by 4

        //division assignment
        int e=20;
        e/=4;
        System.out.println(e);//  5 ==> divides the value by 4

        //remainder assignment
        int f = 200;
        f%=10;
        System.out.println(f);//0 ==> remainder of 200 divided by 10


    }
}

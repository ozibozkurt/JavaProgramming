package practice;

public class UnaryOperators {

    public static void main(String[] args) {
        /*
        + ==> unary plus operator
        - ==> unary minus operator
        ++ ==> increment operator
        -- ==> decrement operator
         */

        int a = -100;
        int b = +200;

        boolean aIsNegative = a<0;
        boolean bIsPositive = b>0;

        System.out.println(aIsNegative);
        System.out.println(bIsPositive);

        int y =25;
        System.out.println(++y);//26
        System.out.println(--y);//25

        int z = 10;
        System.out.println(++z);//11
        System.out.println(--z);//10

        int t = 20;
        System.out.println(t++); //20 //pass first after increment by one
        System.out.println(t);//21
        System.out.println(t--);//21

        int q = 100;
        System.out.println(q--); //100 post increment
        System.out.println(q);//99 post decrement
    }
}

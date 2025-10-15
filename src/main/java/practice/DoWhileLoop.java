package practice;

public class DoWhileLoop {
    public static void main(String[] args) {
        /*
        .Repeatedly executes same set of statement while condition is true
        .The statement is executed once initially then condition is checked at the loop end
        .code in loop body will execute at least once
        do{
        //loop body
        Statement;
        }while(Boolean Expression);

         */

        int i = 0;
        do {
            System.out.println("Hello");
        }while (i>5);
        System.out.println("--------------------------");

        do {
            System.out.println("Hello");
            i++;
        }while (i<5);









    }
}

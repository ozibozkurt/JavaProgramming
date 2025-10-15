package practice;

public class NestedLoop {
    public static void main(String[] args) {
        /*
        .a loop can be nested inside another loop
        .used for repeating a loop
        . each time the outer loop is repeated, the inner loop is reentered and started a new


         */



//print 1-5 for 5 times
        int j;
        for(j =1; j<=5; j++){
            for(int i =1; i<=5;i++){//i:1-5
                //System.out.println(i);//for same line sout(i+" ")
                System.out.print(i+" ");// there is no "ln"
            }
            System.out.println();

        }







    }
}

package practice;

public class CustomMethodParameter {
    public static void main(String[] args) {
        displayValue(15);
        eligibleToVote(23, false);//Not eligible to vote
        eligibleToVote(21, true);//Eligible to vote
        eligibleToVote(14, true); ////Not eligible to vote
        oddOrEven(200);

    }

        /*
        Passing argument to method
        . when we declare a method, parameters can be given
        .parameters passed to the method act like variables
        . used for providing additional information the method must have to perform its task

        public  static void displayValue(int num){
                                              parameter // num is parameter
            System.out.println("The value is: " + num);
            displayValue(5);
         */

    public  static void displayValue(int num) {
        System.out.println("The value is: " + num);
    }

    public static void eligibleToVote(int age, boolean isUSCitizen ) {
        if(age>=18 && isUSCitizen){
            System.out.println("Eligible to vote");
        }else{
            System.out.println("Not eligible to vote");
        }
    }

    public static void oddOrEven(int number){
         if(number % 2 ==0){
             System.out.println(number + " is even number");
         }else{
             System.out.println(number + " is odd number");
         }

    }


}

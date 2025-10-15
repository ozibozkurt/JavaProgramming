package practice;

public class NestedIf {
    public static void main(String[] args) {

        /*
        if(condition){
           if(condition){
               statement
          }
        }
         */

        int score = 75;//invalid score maw should be 100


        if(score>=0 && score <=100) { // if score is valid
            if (score >= 60) {
                System.out.println("Passed");
            } else {
                System.out.println("Failed");
            }

        }else{//if tthe score is not valid
            System.out.println("Invalid score");

        }




    }
}

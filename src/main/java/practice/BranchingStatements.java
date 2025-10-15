package practice;

public class BranchingStatements {
    public static void main(String[] args) {
        /*
        break;==>causes the terminated of the loop
        . tells the interpreter to go onto the next statement of code outside of the loop



         */
        //Break Statement
        for(char i = 'A'; i<= 'E'; i++){
            System.out.println(i);//A,B,C,D,E
            if(i=='C'){
                break;//A,B,C
            }
        }

        for(int i =1; i<=5; i++){
            System.out.println(i);//1,2,3,4,5
            if(i==3){
                break;//1,2,3
            }
        }

        //continue; skips the current iteration of the loop and jumps to the next iteration

        for(char i = 'A'; i<= 'E'; i++){
            if(i=='C'){
                continue; //A,B,D,E
            }
            System.out.println(i);
        }












    }
}

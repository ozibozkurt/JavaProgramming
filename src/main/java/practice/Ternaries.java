package practice;

public class Ternaries {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        int max;

        if(a>b){
            max = a;
        }else{
            max = b;
        }
        System.out.println("----------------");

        int max2 = (a>b) ? a : b;
        System.out.println(max2);


        int score = 65;
        char grade; //A,B,C,D,F
        if(score>=90){
            grade ='A';

        }else if(score >=80){
            grade= 'B';

        }else if(score>=70){
            grade= 'C';

        }else if(score>=65){
            grade= 'D';

        }else{
            grade= 'F';

        }
        System.out.println(grade);
        System.out.println("===================");

        char grade2 = (score>=90)?'A' :(score >=80)?'B' : (score>=70)? 'C' : (score>=65)?'D' : 'F';
        System.out.println(grade2);




    }
}

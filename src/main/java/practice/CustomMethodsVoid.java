package practice;

public class CustomMethodsVoid {
    public static void main(String[] args) {

        displayMessage();//first method will be executed

        System.out.println("Wooden Spoon");

    }
        /*
        .it is a function
        . grouping a series of code fragments to perform a task
        . allow us to reuse the function rather than repeating same set of statement

        declaring a method
        public     static    void             displayMessage(){
        Access      Static   return type        method name
        Modifier    Modifier

                        =====>method body
                        sout("Hello world");

        }
        displayMessage();    ==> calling a method

        void==> does not return anything


         */



        public  static void displayMessage(){
            System.out.println("Hello world");
            System.out.println("I love java");
        }




}

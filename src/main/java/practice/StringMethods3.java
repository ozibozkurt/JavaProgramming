package practice;

public class StringMethods3 {
    public static void main(String[] args) {
        /*


         */

        //isEmpty(): checks if the string length is zero , return type ==> boolean

        String str = "  ";
        boolean r1 = str.isEmpty();//if there is something means it is not empty even if we have empty string
        System.out.println(r1);//false

        //isBlaank() :checks if the string is blank, return type ==> boolean
        String str2 = "     ";
        boolean r2 = str2.isBlank();//it is blank it means there is nothing
        System.out.println(r2);//true


        //equals(String)  : compares the content of the two Strings return types ==> boolean
        String s1 = "Java";
        String  s2 = new String("Java");

        System.out.println(s1.equals(s2));//true
        System.out.println(s1==s2);//false


        //equalsIgnoreCase(): compares the content of the two Strings irrespectivite of the case sensitivity, return type ==> boolean
        String word1 = "JAVA";
        String word2 = "java";
        System.out.println(word1.equals(word2));//false
        System.out.println(word1.equalsIgnoreCase(word2));//true


        //contains(): checks if the given string is contained in the String, return type ==> boolean
        String sentence = "I love Java programming language";
        boolean hasCSharp = sentence.contains("C#");
        System.out.println(hasCSharp);

        boolean hasJava = sentence.contains("Java");
        System.out.println(hasJava);//true


        //startsWith(String): checks if the string started with the given characters, return type ==> boolean
        String name = "Wooden Spoon";
       boolean result1 =  name.startsWith("Wood");
        System.out.println(result1);//true

        boolean result2 = name.startsWith("spoon");
        System.out.println(result2);//false


        //endsWith(String): checks if the string ends with the given characters, return type ==> boolean
        boolean result3 = name.endsWith("Spoon");
        System.out.println(result3);//true



    }
}

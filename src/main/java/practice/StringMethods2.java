package practice;

public class StringMethods2 {
    public static void main(String[] args) {
        /*

         */

        //replace(): (oldvalue, newvalue) replaces all the matchin charactes of the String with given characters, return type ==>String
        String str1 = "Wooden Spoon";
        str1 = str1.replace("o", "e");//Weeden Speen
        System.out.println(str1);

        String sentence1 = "I love Java, Java is the best programming language";
        sentence1 = sentence1.replace("Java", "C#"); //I love C#, C# is the best programming language
        System.out.println(sentence1);


        //replaceFirst(): (oldvalue, new value): replaces the first matching characters of the String with given new chaarcaters, return type ==> String
        String str2 = "Wooden Spoon";
        str2 = str2.replaceFirst("o", "e");// first character will change
        System.out.println(str2);//Weoden Spoon

        String sentence2 = "I love Java, Java is the best programming language";
        sentence2= sentence2.replaceFirst("Java", "c#");
        System.out.println(sentence2);//I love c#, Java is the best programming language


        //substring(begIndex): (begIndex) creates substring starting from the given beginning index to the end of the String , return type ==>String
        String str3 = "Java Programming Language";
        str3 = str3.substring(str3.indexOf("P"));
        System.out.println(str3);//Programming Language

        //substring(begIndex, endIndex): creates substring starting from the given beginning index to the given ending index. return type ==>String
        String str4 = "Java Programming Language";
        String result2 = str4.substring(5, 16);//Programming first one included second one not included
        System.out.println(result2);
        String result3 = str4.substring(str4.indexOf("P"), str4.lastIndexOf(" "));//last space means empty
        System.out.println(result3);//Programming

        String s1 = "I love Java";
        s1 = s1.substring(2, 6);
        System.out.println(s1);//love


        //repeat(N): repeats the string N number of times, return type ==>String
        String str5 = "Java";
        String r = str5.repeat(3);//JavaJavaJava
        System.out.println(r);










    }
}

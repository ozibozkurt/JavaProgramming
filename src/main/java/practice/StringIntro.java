package practice;

public class StringIntro {

    public static void main(String[] args) {
        /*
        creating String object by String Literal
        String  str  =  "Oguzhan Bozkurt";// double quotes
        created in the special memory called String pool

        if you use new keyword
        creates new different object in the heap






         */
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "Java";
        System.out.println(str1);//Java
        System.out.println(str2);//Java
        System.out.println(str3);//Java

        System.out.println(str1 == str2);//true
        System.out.println(str2 == str3);//true
        System.out.println(str1 == str3);//true

//        if you use new keyword
//        creates new different object in the heap

        String s1 = new String("Java");
        String s2 = new String("Java");
        System.out.println( s1==s2);//false because Java is different in heap, a new object was created every time if you use new keyword

        String name = "Oguzhan Bozkurt";//string is immutable
        name.toUpperCase();//thats why you will see Oguzhan Bozkurt on the console NOT OGUZHAN BOZKURT
        System.out.println(name);//Oguzhan Bozkurt
        name = name.toUpperCase();//if you assign a new string it will change
        System.out.println(name);//OGUZHAN BOZKURT








    }
}

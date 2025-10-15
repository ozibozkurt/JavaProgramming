package practice;

public class StringMethods1 {
    public static void main(String[] args) {
        /*

        every character in string has an index number
        index numbers start from zero
        String str = "Java  !";
                      0123456

   most common string methods
charAt()            length()            toLowerCase()
toUpperCase()       trim()              indexOf()
lastIndexOf()       replace()           replaceFirst()
substring()         repeat()            isEmpty()
isBlank()           equals()            equalsIgnoreCase()
contains()          startsWith()        endsWith()



         */

        //charAt(int index): returns the char at given index, return type --> char
        String str = "Cydeo";//return 3. index
        //index:      01234
        char ch1=str.charAt(2);
        System.out.println(str.charAt(2));
        System.out.println(ch1);


        //length(): returns the total number of characters, return type -->int==> start from 1
        String str2 = "Wooden Spoon";
       int n1 =  str2.length();
        System.out.println(n1);//12

        int lastIndex = str2.length() -1;
        System.out.println(lastIndex); //11


        //toLowerCase(): returns the all  lower case version of the String, return type ==> String
        String str3 = "Java";//string is immutable unchangeble==> assign a new container
        System.out.println(str3);//Java
        str3 =str3.toLowerCase();
        System.out.println(str3);//java


        //toUpperCase(): returns the all upper case version of the String, return type ==> String
        String str4 = "Java";
        str4 = str4.toUpperCase();// string is immutable thats why we assigned a new value
        System.out.println(str4);


        //trim(): returns the string without all the white spaces (unused space), return type ==>String
        String  str5 = "      Java Programming       Language     ";
        str5 = str5.trim();//"Java Programming       Language"
        System.out.println(str5);//unused spaces from beginning and end


        //indexOf():returns the first matchin character index number return type ==>int
        String str6 = "Wooden Spoon";
        int indexNumOfFirstO = str6.indexOf("o");
        System.out.println(indexNumOfFirstO); //1 because first o is one, index starts from zero
        int indexNumOfSecondO = str6.indexOf("od");//second o
        System.out.println(indexNumOfSecondO);//2

        //int indexNumOfThirdO = str6.indexOf("po") +1;//should be unique, it will give p and +1
        int indexNumOfThirdO = str6.indexOf("oon");//should be unique, it will give o
        System.out.println(indexNumOfThirdO);


        //lastIndexOf(): returns the last matching character index number, return type ==> int
        String  str7 = "Wooden Spoon";
        int indexNumOfLastO = str7.lastIndexOf("o");
        System.out.println(indexNumOfLastO);









    }


}

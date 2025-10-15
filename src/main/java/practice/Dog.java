package practice;

public class Dog {
//instance variables, inside the class, also known as Attributes

    public  String  name;
    public  String  breed;
    public char gender;
    public  String  size;
    public  int age;
    public  String  color;

    //instance methods
    public void eat(){
        System.out.println(name+ " is eating food" );
    }
    public void drink(){
        System.out.println(name+ " is drink water" );
    }
    public void play(){
        System.out.println(name+ " is playing" );
    }

    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", breed='" + breed + '\'' +
                ", gender=" + gender +
                ", size='" + size + '\'' +
                ", age=" + age +
                ", color='" + color + '\'' +
                '}';
    }
}

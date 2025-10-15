package org.example.inheritance;

public class Dog extends Animal {

    public  void  bark(){
        System.out.println(name+" is barking");
    }

    public  Dog(String name, String  breed, char gender, int age, String size, String color){
        super(name, breed, gender, age, size, color);//control, @ , spave is short way to type
    }



}

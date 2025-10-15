package org.example.inheritance;

import org.w3c.dom.ls.LSOutput;

public class Cat extends Animal{

    public Cat(String name, String breed, char gender, int age, String size, String color) {
        super(name, breed, gender, age, size, color);
    }

    public void stratch(){
        System.out.println(name+ " is stractching");
    }







}

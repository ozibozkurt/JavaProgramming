package org.example.inheritance;

import java.sql.SQLOutput;

public class Zoo {

    public static void main(String[] args) {

//        Dog dog = new Dog();
//        dog.name = "Lucy";
//        dog.breed = "Husky";
//        dog.gender = 'F';
//        dog.age = 4;
//        dog.size = "Large";
//        dog.color = "White";
//
//        dog.bark();
//        dog.sleep();
//        System.out.println(dog);
//
//
//        Cat cat = new Cat();
//        cat.name = "Jermy";
//        cat.breed = "Ragdoll";
//        cat.gender = 'M';
//        cat. age = 5;
//        cat.size = "Small";
//        cat.color = "Gray";
//
//        cat.stratch();
//        cat.sleep();
//        System.out.println(cat);
//
//
//        Fish fish = new Fish();
//        fish.name = "Nemo";
//        fish.breed = "Clownfish";
//        fish.gender = 'M';
//        fish.age = 2;
//        fish.size = "Small";
//        fish.color = "Orange";
//
//        fish.sleep();
//        fish.swim();
//        System.out.println(fish);
        //because now we dont have default constructor


       Dog dog = new Dog("Lucy", "Husky", 'F', 2, "Large", "White");
        System.out.println(dog);

        Cat cat = new Cat("Max", "Ragdoll", 'M', 4, "Small", "Black");
        System.out.println(cat);

        Fish fish = new Fish("Nemo", "Clownfish", 'M', 2, "Small", "Orange");
        System.out.println(fish);




    }
}

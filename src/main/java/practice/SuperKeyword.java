package practice;

public class SuperKeyword {
    public static void main(String[] args) {

        /*
What is inherited to sub class?

 - All the accessible variables & methods (depending on the access modifier)
 - Private variables and methods are not inherited.
 - Constructors are not inherited, but child class must call one of parent class' constructor

 Calling the Super Class Constructor

- If parent class has default constructor, sub class calls it implicitly, otherwise super class' constructor need to be called explicitly in the sub class
- The super keyword refers to an object's super class. We can use the super key word to call a superclass constructor


Super keyword

- `super()` is used to call Parent class constructor from Child class constructor
- If parent class has default (No-Argument) constructor, compiler will put `super()` automatically
- If parent class only has constructor with parameters, then child constructor MUST make a matching `super(params)` call

public class Animal {
    public String name;
    public String breed;
    public String size;

    public Animal(String name, String breed, String size) {
        this.name = name;
        this.breed = breed;
        this.size = size;
    }

    public void eat() {
        System.out.println(name + " is eating");
    }
}

public class Dog extends Animal {
    public Dog(String name, String breed, String size) {
        super(name, breed, size);
    }
}

.Animal,zoo,dog,fish,cat class

         */





    }
}

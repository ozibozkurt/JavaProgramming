package practice;

public class DogObjects {
    /*
creating an object/instance
the new keyword is used to create an instance of a class.
Dog           dog1       =        new        Dog();
Class name    object name       keyword     constructor
     */

    public static void main(String[] args) {

        Dog dog1 = new Dog();
        dog1.name = "Lucy";
        dog1.breed = "Husky";
        dog1.size = "Large";
        dog1.age= 5;
        dog1.color= "White";
        dog1.gender= 'F';

        Dog dog2 = new Dog();
        dog2.name = "Max";
        dog2.breed = "German Shepherd";
        dog2.size = "small";
        dog2.age= 1;
        dog2.color= "Black";
        dog2.gender= 'M';


        System.out.println(dog1);
        System.out.println(dog2);

        dog1.eat();
        dog2.play();



    }


}

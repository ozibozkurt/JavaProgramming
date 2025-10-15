package practice;

public class StaticCircle {

        /*
 - Declared with 'static' keyword
 - Belongs to the class and can be called using the class name
 - Only one copy exists for all objects of the class
 - All objects share the same static copy

 Static Variables:

 - Refer to the common property of all objects
 - Memory is allocated only once in the class area at the time of class loading
 - A single copy is shared by all instances of the class
 - Any change to a static variable affects all instances

  Static Methods:

 - If we declare any methods as static, it's known as a static method
 - Can be called using the class name, without creating objects
 - Objects can also call static methods
 - Static methods only accept static members



         */

        public  double radius;
        public static double pi = 3.14; //there is only one single copy shared by all objects

    public StaticCircle(double radius) {
        this.radius = radius;
    }


    //  public static double calcArea(){ // if we type static methods we cant use instance variable like radius
          //  return radius * radius * pi;//static method does not accept instance variable like radius

        public  double calcArea(){
        return  radius * radius * pi;
        }

        public  double calcPerimeter() {
        return  2 * radius * pi;
        }

        public  static void  printPI() {//if we dont use any instance variable so we can create static method
            System.out.println(pi);
        }


    public String toString() {
        return "StaticCircle{" +
                "radius=" + radius +
                '}';
    }


}

package practice;

public class MethodOverriding {
    public static void main(String[] args) {
        /*
        Method Overriding
- Giving different implementations to the method
- One method having multiple different implementations
- Overriding a method must take place in subclass
- Less memory usage and Improves the reusability of our code

Method Overriding Rules
- Must happen in the subclass
- Return type, method name and parameters of the overridden method must be same
- Access modifier of the overridden method needs to be same or more visible
- We can not override methods with private access modifier, or with static & final specifiers
- Only the instance methods (not private & not final) can be overridden

public class Shape {
    public double area() {
        return 0;
    }
    public double perimeter() {
        return 0;
    }
}

public class Circle extends Shape {
    public double radius;
    public static double pi = 3.14;

    @Override
    public double area() {
        return radius * radius * pi;
    }

    @Override
    public double perimeter() {
        return 2 * radius * pi;
    }
}





         */
    }
}

package practice;

public class Employee {


        /*
         - A special method that every class must have
        - It's used when we create objects of a class
        - We can use constructors to initialize the object's instance variables
        - Execution of a constructor always depends on the object

// Creating Constructors:
// - A constructor is a special method in a class
// - It must have the same name as the class
// - It has no return type and no return specifier

// Examples:
public class Car {
    public Car() {
        // Default constructor
    }
}

public class Employee {
    public Employee(int age) {
        // Parameterized constructor
    }
}



         */



    public String name;
    public char gender;
    public String jobTitle;
    public double salary;
    //able to print the object we need toString. raght ckick, generate, toString

    public Employee(String name, char gender, String jobTitle, double salary){
        this.name = name;
        this.gender = gender;
        this.jobTitle = jobTitle;
        this.salary = salary;


    }

    //constructor name has to be same with class name


    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", gender=" + gender +
                ", jobTitle='" + jobTitle + '\'' +
                ", salary=" + salary +
                '}';
    }
}

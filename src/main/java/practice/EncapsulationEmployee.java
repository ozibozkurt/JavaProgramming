package practice;

public class EncapsulationEmployee {
    /*
 - An object hides its internal data from code that’s outside the class
 - Only the current class’ methods can directly access and make changes to the instance variables
 - Hide an instance variable by giving private access modifier, and making the methods that access those fields public
 - These public methods are called getters & setters (accessor and mutator)


 Getters & Setters

- Both are public instance methods, used to protect our data and make our code more secure.
- Getter is used for reading the private data (instance variable) only.
- Setter is used for writing (modifying) the private data (instance variable) only.

Getter Method
- An instance return method that returns the private instance variable
- Does not pass any parameter
- Return type must match with the data type of the private instance variable

public class Person {
    private int age;
    public int getAge() {
        return age;
    }
}

Setter Method
- An instance return method with the return type of void.
- Passes a parameter, and the parameter will be assigned to the private instance variable.
- Data type of the parameter must match with the data type of the private instance variable.

public class Person {
    private String name;
    public void setAge(String name) {
        this.name = name;
    }
}






     */

    private String  name;
    private double salary;

    public   String  getName(){
        return  name;
    }

    public void setName(String name){
        this.name = name;

    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {

        if (salary <= 0) {
            System.err.println("Invalid Salary: " + salary);
            System.exit(0);
        }
        this.salary = salary;
    }//right click, generate, geter and setter==>short way
}

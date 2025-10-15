package practice;

public class EncapsulationEmployeeObject {
    public static void main(String[] args) {
        EncapsulationEmployee employee1 = new EncapsulationEmployee();
        //employee1.name= "Josh";//can not accec that is private
        employee1.setName("Josh");
        employee1.setSalary(120000);

        System.out.println(employee1.getName());
        System.out.println(employee1.getSalary());







    }
}

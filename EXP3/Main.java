class Employee {
    int age;
    String name, designation;
    double salary;

    public Employee(String name) {
        this.name = name;
    }

    public void empAge(int empAge) {
        age = empAge;
    }

    public void empDesignation(String empDesig) {
        designation = empDesig;
    }

    public void empSalary(double sal) {
        salary = sal;
    }

    public void printEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Employee empOne = new Employee("Dora");
        Employee empTwo = new Employee("Vani");

        empOne.empAge(30);
        empOne.empDesignation("Software Developer");
        empOne.empSalary(9000);
        empOne.printEmployee();

        empTwo.empAge(28);
        empTwo.empDesignation("Software Engineer");
        empTwo.empSalary(70000);
        empTwo.printEmployee();
    }
}

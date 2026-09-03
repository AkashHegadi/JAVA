public class Employee1 {

    String name;
    int salary;

    // Constructor
    Employee1(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method
    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: ₹" + salary);
    }

    public static void main(String[] args) {

        Employee1 e1 = new Employee1("Akash", 30000);

        e1.display();
    }
}
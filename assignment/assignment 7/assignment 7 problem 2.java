
import java.util.Scanner;

class Employee {

    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        employeeName = "";
        employeeID = 0;
        salary = 0;
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }
    public int getEmployeeID() {
        return employeeID;
    }
    public double getSalary() {
        return salary;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();
        input.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter ID: ");
            int id = input.nextInt();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i] = new Employee(name, id, salary);
        }

        if (n > 0) {
            employees[0].increaseSalary(10);
        }

        System.out.println("\nEmployees Information:");

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Name: " + employees[i].getEmployeeName());
            System.out.println("ID: " + employees[i].getEmployeeID());
            System.out.println("Salary: " + employees[i].getSalary());
            System.out.println("High Salary? " + employees[i].isHighSalary());
        }

    }
}


public class Employee {

    private int employeeId;
    private String name;
    private double basicSalary;

    // Constructor
    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }
    public double calculateSalary() {
        return basicSalary;
    }
    public double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }
    public void displayInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
    @Override
    public String toString() {
        return "Employee ID: " + employeeId
                + ", Name: " + name
                + ", Basic Salary: " + basicSalary;
    }
}

public class Lecturer extends Employee {

    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary,
                    String specialization, int numberOfCourses) {

        super(employeeId, name, basicSalary);

        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Specialization: " + specialization);
        System.out.println("Number of Courses: " + numberOfCourses);
    }

    // Override toString
    @Override
    public String toString() {
        return super.toString()
                + ", Specialization: " + specialization
                + ", Number of Courses: " + numberOfCourses;
    }
}


public class AdministrativeEmployee extends Employee {

    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name,
                                  double basicSalary,
                                  String department, int workingHours) {

        super(employeeId, name, basicSalary);

        this.department = department;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Department: " + department
                + ", Working Hours: " + workingHours;
    }
}

public class Main {

    public static void main(String[] args) {

        Lecturer lecturer = new Lecturer(
                101, "Ahmed", 10000, "Computer Science", 3
        );

        AdministrativeEmployee admin = new AdministrativeEmployee(
                102, "Mohamed", 6000, "HR", 160
        );

        System.out.println("===== Lecturer Information =====");
        lecturer.displayInfo();

        System.out.println("\n===== Administrative Employee Information =====");
        admin.displayInfo();

        System.out.println("\n===== Salaries =====");
        System.out.println("Lecturer Salary: " + lecturer.calculateSalary());
        System.out.println("Admin Salary: " + admin.calculateSalary());

        System.out.println("\n===== Salary With Bonus =====");
        System.out.println("Lecturer Salary With Bonus: "
                + lecturer.calculateSalary(2000));

        System.out.println("Admin Salary With Bonus: "
                + admin.calculateSalary(1000));

        System.out.println("\n===== Objects Information =====");
        System.out.println(lecturer);
        System.out.println(admin);
        System.out.println("\n===== Polymorphism =====");

        Employee emp = new Lecturer(
                103, "Ali", 12000, "Software Engineering", 2
        );

        System.out.println("Salary: " + emp.calculateSalary());
    }
}

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/*
Unit 3 Project 3: Employee
Create an Employee class with name, salary, hireDate; compute years of service.
Author: Michael Efrece
Course: COP2800
*/

public class Employee {

    // Attributes
    String name;
    double salary;
    LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Method: calculate full years between hire date and today
    public int getYearsOfService() {
        LocalDate today = LocalDate.now();
        int years = Period.between(this.hireDate, today).getYears();
        return years;
    }

    // Method: return a readable description of the employee
    public String toString() {
        String output = "Employee [Name: " + this.name +
                        ", Salary: $" + String.format("%.2f", this.salary) +
                        ", Hire Date: " + this.hireDate + "]";
        return output;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for employee details
        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        input.nextLine(); // clear leftover newline after nextDouble

        System.out.print("Enter hire date (YYYY-MM-DD): ");
        String dateInput = input.nextLine();
        LocalDate hireDate = LocalDate.parse(dateInput);

        // Create Employee object
        Employee emp = new Employee(name, salary, hireDate);

        // Print employee info and years of service
        System.out.println("\n" + emp.toString());
        System.out.println("Years of service: " + emp.getYearsOfService());

        input.close();
    }
}

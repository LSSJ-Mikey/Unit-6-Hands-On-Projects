import java.util.ArrayList;
import java.util.Scanner;

/*
Unit 3 Project 4: Student
Create a Student class with name, grade, course list; add/remove courses via menu.
Author: Michael Efrece
Course: COP2800
*/

public class Student {

    // Attributes
    String name;
    String grade;
    ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<String>();
    }

    // Method: add a course to the list
    public void addCourse(String course) {
        this.courses.add(course);
        System.out.println("\"" + course + "\" added to your course list.");
    }

    // Method: remove a course from the list
    public void removeCourse(String course) {
        boolean removed = this.courses.remove(course);
        if (removed) {
            System.out.println("\"" + course + "\" removed from your course list.");
        } else {
            System.out.println("Course \"" + course + "\" not found in your list.");
        }
    }

    // Method: print all current courses
    public void listCourses() {
        if (this.courses.isEmpty()) {
            System.out.println("No courses enrolled yet.");
        } else {
            System.out.println("Current courses:");
            for (int i = 0; i < this.courses.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + this.courses.get(i));
            }
        }
    }

    // Method: return a readable description of the student
    public String toString() {
        String output = "Student [Name: " + this.name +
                        ", Grade: " + this.grade +
                        ", Courses Enrolled: " + this.courses.size() + "]";
        return output;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for student info and create Student object
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter grade level (e.g. Freshman, Sophomore): ");
        String grade = input.nextLine();

        Student student = new Student(name, grade);
        System.out.println("\nStudent created: " + student.toString());

        // Menu loop
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. List Courses");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine(); // clear leftover newline

            if (choice == 1) {
                System.out.print("Enter course name to add: ");
                String course = input.nextLine();
                student.addCourse(course);
            } else if (choice == 2) {
                System.out.print("Enter course name to remove: ");
                String course = input.nextLine();
                student.removeCourse(course);
            } else if (choice == 3) {
                student.listCourses();
            } else if (choice == 4) {
                System.out.println("\nFinal student info: " + student.toString());
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }

        input.close();
    }
}

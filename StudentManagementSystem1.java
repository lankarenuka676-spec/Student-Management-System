
package com.student.management;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("================================");

            int choice = readInteger(sc, "Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    updateStudent(sc);
                    break;

                case 5:
                    deleteStudent(sc);
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Student Management System!"
                    );
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Select 1 to 6.");
            }
        }
    }

    // Read Integer Safely
    public static int readInteger(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }

    // Add Student
    public static void addStudent(Scanner sc) {

        System.out.println("\n===== ADD STUDENT =====");

        int id = readInteger(sc, "Enter Student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive!");
            return;
        }

        if (StudentDAO.searchStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        int age = readInteger(sc, "Enter Student Age: ");

        if (age <= 0) {
            System.out.println("Age must be greater than zero!");
            return;
        }

        System.out.print("Enter Student Course: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        Student s = new Student(id, name, age, course);

        if (StudentDAO.addStudent(s)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student!");
        }
    }

    // View All Students
    public static void viewStudents() {

        System.out.println("\n===== ALL STUDENT DETAILS =====");

        ArrayList<Student> students = StudentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    public static void searchStudent(Scanner sc) {

        System.out.println("\n===== SEARCH STUDENT =====");

        int id = readInteger(sc, "Enter Student ID: ");

        Student s = StudentDAO.searchStudent(id);

        if (s != null) {
            System.out.println("\nStudent Found!");
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    public static void updateStudent(Scanner sc) {

        System.out.println("\n===== UPDATE STUDENT =====");

        int id = readInteger(sc, "Enter Student ID: ");

        Student s = StudentDAO.searchStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nCurrent Student Details:");
        s.display();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        int age = readInteger(sc, "Enter New Age: ");

        if (age <= 0) {
            System.out.println("Age must be greater than zero!");
            return;
        }

        System.out.print("Enter New Course: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        s.name = name;
        s.age = age;
        s.course = course;

        if (StudentDAO.updateStudent(s)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student!");
        }
    }

    // Delete Student
    public static void deleteStudent(Scanner sc) {

        System.out.println("\n===== DELETE STUDENT =====");

        int id = readInteger(sc, "Enter Student ID: ");

        Student s = StudentDAO.searchStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nStudent Details:");
        s.display();

        System.out.print("Are you sure you want to delete? (yes/no): ");

        String confirm = sc.nextLine().trim();

        if (confirm.equalsIgnoreCase("yes")) {

            if (StudentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Failed to delete student!");
            }

        } else {
            System.out.println("Delete operation cancelled!");
        }
    }
}

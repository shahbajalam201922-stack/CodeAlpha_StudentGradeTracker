package com.codealpha.studenttracker;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    // Student Add
    public static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = scanner.nextDouble();
        scanner.nextLine();

        students.add(new Student(name, marks));

        System.out.println("Student added successfully!");
    }

    // All Students
    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        System.out.println("\n----- STUDENT LIST -----");

        for (Student student : students) {
            System.out.println("Name: " + student.getName()
                    + " | Marks: " + student.getMarks());
        }
    }

    // Average, Highest And Lowest 
    public static void displaySummary() {

        if (students.isEmpty()) {
            System.out.println("No data available!");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        Student highestStudent = students.get(0);
        Student lowestStudent = students.get(0);

        for (Student student : students) {

            total += student.getMarks();

            if (student.getMarks() > highest) {
                highest = student.getMarks();
                highestStudent = student;
            }

            if (student.getMarks() < lowest) {
                lowest = student.getMarks();
                lowestStudent = student;
            }
        }

        double average = total / students.size();

        System.out.println("\n===== STUDENT GRADE SUMMARY =====");
        System.out.println("Total Students: " + students.size());
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Highest Score: " + highest
                + " (" + highestStudent.getName() + ")");
        System.out.println("Lowest Score: " + lowest
                + " (" + lowestStudent.getName() + ")");
        System.out.println("=================================");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Display Summary Report");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    displaySummary();
                    break;

                case 4:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
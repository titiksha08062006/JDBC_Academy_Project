
package com.techforge.jdbc;

import java.sql.Connection;
import java.util.Scanner;

/** Console JDBC CRUD application for classroom demonstrations. */

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final StudentDAO students = new StudentDAO();
    private static final CourseDAO courses = new CourseDAO();

    public static void main(String[] args) {

        try (Connection c = DBConnection.getConnection()) {
            System.out.println("Connected to database: " + c.getCatalog());
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            System.out.println("Check MySQL service, database and db.properties.");
            return;
        }

        boolean run = true;

        while (run) {

            System.out.println("\n===== ACADEMY JDBC MENU =====");

            System.out.println("1. Display students");
            System.out.println("2. Add student");
            System.out.println("3. Update student's course");
            System.out.println("4. Delete student");
            System.out.println("5. Display courses");
            System.out.println("6. Add course with description and class name");
            System.out.println("7. Update course fee");
            System.out.println("8. Delete course");
            System.out.println("9. Fetch students whose course fees are above 5000");
            System.out.println("0. Exit");

            int choice = readInt("Choice: ");

            switch (choice) {

                case 1 -> students.displayAll();

                // Add student with interested subject
                case 2 -> {
                    int id = readInt("Student ID: ");
                    String name = readText("Full name: ");
                    String email = readText("Email: ");
                    int age = readInt("Age: ");
                    String course = readText("Course: ");
                    String subject = readText("Interested subject: ");

                    students.add(id, name, email, age, course, subject);
                }

                case 3 -> {
                    int id = readInt("Student ID: ");
                    String course = readText("New course: ");

                    students.updateCourse(id, course);
                }

                case 4 -> students.delete(
                        readInt("Student ID to delete: ")
                );

                case 5 -> courses.displayAll();

                // Add course with description and class name
                case 6 -> {
                    int id = readInt("Course ID: ");
                    String name = readText("Course name: ");
                    String description = readText("Course description: ");
                    String className = readText("Class name: ");
                    double fee = readDouble("Fee: ");

                    courses.add(id, name, description, className, fee);
                }

                case 7 -> {
                    int id = readInt("Course ID: ");
                    double fee = readDouble("New fee: ");

                    courses.updateFee(id, fee);
                }

                case 8 -> courses.delete(
                        readInt("Course ID to delete: ")
                );

                // Fetch students whose course fees are greater than 5000
                case 9 -> students.displayStudentsWithFeesAbove5000();

                case 0 -> {
                    run = false;
                    System.out.println("Goodbye!");
                }

                default -> System.out.println("Invalid menu choice.");
            }
        }

        sc.close();
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(readText(prompt));

                if (v >= 0 && Double.isFinite(v)) {
                    return v;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println("Enter a valid non-negative number.");
        }
    }
}
 
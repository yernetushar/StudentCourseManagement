package org.example;

import org.example.model.Student;
import org.example.service.StudentManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student\n2. View All\n3. Marks > 70\n4. Group by Course\n5. Sort by Marks\n6. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        manager.addStudent(new Student(id, name, course, marks));
                        break;

                    case 2:
                        manager.getAll().forEach(System.out::println);
                        break;

                    case 3:
                        System.out.println("Students with Marks > 70:");
                        manager.getHighScorers().forEach(System.out::println);
                        break;

                    case 4:
                        manager.groupByCourse();
                        break;

                    case 5:
                        System.out.println("Students Sorted by Marks (High to Low):");
                        manager.sortByMarks().forEach(System.out::println);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid option. Try 1-6.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
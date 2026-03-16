package com.sms;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice != 5) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine();

                    Student newStudent = new Student(name, email, course);
                    studentDAO.addStudent(newStudent);
                    break;
                case 2:
                    System.out.println("\n--- List of Students ---");
                    List<Student> students = studentDAO.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.printf("ID: %d | Name: %s | Email: %s | Course: %s%n",
                                    s.getId(), s.getName(), s.getEmail(), s.getCourse());
                        }
                    }
                    System.out.println("------------------------");
                    break;
                case 3:
                    System.out.print("Enter student ID to update: ");
                    int updateId;
                    try {
                        updateId = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format.");
                        break;
                    }
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    System.out.print("Enter new course: ");
                    String newCourse = scanner.nextLine();

                    Student updatedStudent = new Student(updateId, newName, newEmail, newCourse);
                    studentDAO.updateStudent(updatedStudent);
                    break;
                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId;
                    try {
                        deleteId = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format.");
                        break;
                    }
                    studentDAO.deleteStudent(deleteId);
                    break;
                case 5:
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 5.");
            }
        }
        scanner.close();
    }
}

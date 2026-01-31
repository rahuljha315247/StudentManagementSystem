package com.sms.app;

import java.util.Scanner;
import com.sms.model.Student;
import com.sms.service.StudentService;
import com.sms.service.impl.StudentServiceImpl;
import com.sms.exception.StudentNotFoundException;
import com.sms.util.InputValidator;

public class StudentManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentServiceImpl(5);

        while (true) {
            System.out.println("\n---- Student Management System ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter number only.");
                sc.nextLine();
                continue;
            }

            try {
                switch (choice) {

                    case 1:
                    	int id;
                    	while (true) {
                    	    System.out.print("Enter ID: ");
                    	    try {
                    	        id = sc.nextInt();
                    	        sc.nextLine(); // buffer clear

                    	        if (id <= 0) {
                    	            System.out.println("ID must be a positive number.");
                    	            continue;
                    	        }
                    	        break;

                    	    } catch (Exception e) {
                    	        System.out.println("Invalid ID! Please enter numeric value only.");
                    	        sc.nextLine(); // wrong input clear
                    	    }
                    	}

                        // ✅ NAME validation
                        String name;
                        while (true) {
                            System.out.print("Enter Name: ");
                            name = sc.nextLine();

                            if (InputValidator.isValidName(name)) {
                                break;
                            }
                            System.out.println("Invalid name! Only alphabets allowed.");
                        }

                        int age;
                        while (true) {
                            System.out.print("Enter Age: ");
                            try {
                                age = sc.nextInt();
                                sc.nextLine();

                                if (age <= 0 || age > 100) {
                                    System.out.println("Invalid age.");
                                    continue;
                                }
                                break;

                            } catch (Exception e) {
                                System.out.println("Age must be numeric.");
                                sc.nextLine();
                            }
                        }

                        // ✅ COURSE validation
                        String course;
                        while (true) {
                            System.out.print("Enter Course: ");
                            course = sc.nextLine();

                            if (InputValidator.isValidName(course)) {
                                break;
                            }
                            System.out.println("Invalid course! Only alphabets allowed.");
                        }

                        double marks;
                        while (true) {
                            System.out.print("Enter Marks: ");
                            try {
                                marks = sc.nextDouble();
                                sc.nextLine(); // buffer clear

                                if (marks < 0 || marks > 100) {
                                    System.out.println("Marks must be between 0 and 100.");
                                    continue;
                                }
                                break;

                            } catch (Exception e) {
                                System.out.println("Invalid marks! Please enter numeric value only.");
                                sc.nextLine(); // discard wrong input
                            }
                        }

                        
                        service.addStudent(new Student(id, name, age, course, marks));
                        break;

                    case 2:
                        service.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter ID to search: ");
                        int searchId = sc.nextInt();
                        System.out.println(service.searchStudent(searchId));
                        break;

                    case 4:
                        System.out.print("Enter ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double newMarks = sc.nextDouble();

                        service.updateStudent(updateId,
                                new Student(updateId, newName, newAge, newCourse, newMarks));
                        break;

                    case 5:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();
                        service.deleteStudent(deleteId);
                        break;

                    case 6:
                        System.out.println("Exiting application...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

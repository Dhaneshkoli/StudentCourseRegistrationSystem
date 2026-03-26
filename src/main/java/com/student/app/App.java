package com.student.app;

import java.util.Scanner;

import com.student.exception.InvalidMarksException;
import com.student.model.Student;
import com.student.service.StudentService;

public class App {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n1 Add Student");
            System.out.println("2 View All Students");
            System.out.println("3 Students with Marks > 70");
            System.out.println("4 Group Students by Course");
            System.out.println("5 Sort Students by Marks");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        service.addStudent(new Student(id, name, course, marks));

                    } catch (InvalidMarksException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    service.displayAll();
                    break;

                case 3:
                    service.studentsAbove70();
                    break;

                case 4:
                    service.groupByCourse();
                    break;

                case 5:
                    service.sortByMarks();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    

	}

}

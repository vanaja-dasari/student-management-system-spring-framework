package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service =
                context.getBean(StudentService.class);

            System.out.println("==================================================");
            System.out.println("          STUDENT MANAGEMENT SYSTEM");
            System.out.println("              SPRING FRAMEWORK");
            System.out.println("==================================================");

            System.out.println("\n--- ADD STUDENTS ---");

            service.registerStudent(
                new Student(1, "Rahul Sharma", "rahul@example.com", "Java", 22)
            );

            service.registerStudent(
                new Student(2, "Priya Reddy", "priya@example.com", "Angular", 21)
            );

            service.registerStudent(
                new Student(3, "Anil Kumar", "anil@example.com", "Python", 23)
            );

            System.out.println("\n--- VIEW STUDENTS ---");

            service.displayStudents();

            System.out.println("\n--- SEARCH EXISTING STUDENT ---");

            service.searchStudent(2);

            System.out.println("\n--- SEARCH MISSING STUDENT ---");

            service.searchStudent(10);

            System.out.println("\n--- UPDATE STUDENT ---");

            service.updateStudent(
                new Student(
                    2,
                    "Priya Reddy",
                    "priya@example.com",
                    "Data Engineering",
                    21
                )
            );

            System.out.println("\n--- VIEW AFTER UPDATE ---");

            service.displayStudents();

            System.out.println("\n--- DELETE STUDENT ---");

            service.deleteStudent(1);

            System.out.println("\n--- VIEW AFTER DELETE ---");

            service.displayStudents();

            System.out.println("\n--- INVALID STUDENT TEST ---");

            try {

                service.registerStudent(
                    new Student(
                        4,
                        "A",
                        "invalid-email",
                        "Java",
                        12
                    )
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Validation Error: " + e.getMessage()
                );
            }
            System.out.println("\n--- DUPLICATE ID TEST ---");

            try {

                service.registerStudent(
                    new Student(
                        2,
                        "Test Student",
                        "test@example.com",
                        "Java",
                        20
                    )
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Validation Error: " + e.getMessage()
                );
            }
            System.out.println("\n--- DUPLICATE EMAIL TEST ---");

            try {

                service.registerStudent(
                    new Student(
                        5,
                        "Test Student",
                        "priya@example.com",
                        "Java",
                        20
                    )
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Validation Error: " + e.getMessage()
                );
            }
            System.out.println("\n--- INVALID AGE TEST ---");

            try {

                service.registerStudent(
                    new Student(
                        6,
                        "Test Student",
                        "testage@example.com",
                        "Java",
                        12
                    )
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Validation Error: " + e.getMessage()
                );
            }
            System.out.println("\n--- DELETE MISSING STUDENT TEST ---");

            service.deleteStudent(99);

            System.out.println("\n--- FINAL STUDENT LIST ---");

            service.displayStudents();

            System.out.println("\n===== PROGRAM COMPLETED =====");
        }
    }
}
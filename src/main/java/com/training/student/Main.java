package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service = context.getBean(StudentService.class);

            System.out.println("========== STUDENT MANAGEMENT SYSTEM ==========");

            System.out.println("\n========== REGISTER STUDENTS ==========");
            service.registerStudent(new Student(101, "Vaishnavi", "vaish@gmail.com", "Java", 22));
            service.registerStudent(new Student(102, "Rahul", "rahul@gmail.com", "Angular", 23));
            service.registerStudent(new Student(103, "Priya", "priya@gmail.com", "Python", 21));

            System.out.println("\n========== ALL STUDENTS ==========");
            service.displayStudents();

            System.out.println("\n========== SEARCH EXISTING STUDENT ==========");
            service.searchStudent(101);

            System.out.println("\n========== SEARCH MISSING STUDENT ==========");
            service.searchStudent(999);

            System.out.println("\n========== UPDATE STUDENT ==========");
            service.updateStudent(new Student(102, "Rahul", "rahul@gmail.com", "Spring Framework", 23));
            service.searchStudent(102);

            System.out.println("\n========== DELETE STUDENT ==========");
            service.deleteStudent(103);

            System.out.println("\n========== STUDENTS AFTER DELETE ==========");
            service.displayStudents();

            System.out.println("\n========== INVALID INPUT TEST ==========");
            try {
                service.registerStudent(new Student(104, "", "wrong-email", "Java", 15));
            } catch (IllegalArgumentException exception) {
                System.out.println("Validation error: " + exception.getMessage());
            }
        }
    }
}

package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {
    private final StudentRepository repository;

    // Constructor injection: Spring supplies the repository object.
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void registerStudent(Student student) {
        validate(student);
        if (repository.save(student)) {
            System.out.println("Student registered successfully!");
        } else {
            System.out.println("Registration failed: student ID already exists.");
        }
    }

    public void displayStudents() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println("------------------------------");
            System.out.println(student);
        }
    }

    public void searchStudent(int id) {
        repository.findById(id).ifPresentOrElse(
                student -> {
                    System.out.println("Student found successfully!");
                    System.out.println(student);
                },
                () -> System.out.println("Student not found. ID: " + id)
        );
    }

    public void updateStudent(Student student) {
        validate(student);
        if (repository.update(student)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Update failed: student not found.");
        }
    }

    public void deleteStudent(int id) {
        if (repository.deleteById(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Delete failed: student not found.");
        }
    }

    private void validate(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student details cannot be null.");
        }
        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than zero.");
        }
        if (student.getFullName() == null || student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (student.getEmail() == null || !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }
        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100.");
        }
    }
}

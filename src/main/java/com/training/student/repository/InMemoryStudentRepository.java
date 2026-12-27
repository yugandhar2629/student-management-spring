package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.training.student.model.Student;

public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();

    @Override
    public boolean save(Student student) {
        if (findById(student.getId()).isPresent()) {
            return false; // Student ID already exists
        }
        students.add(student);
        return true;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    @Override
    public boolean update(Student updatedStudent) {
        Optional<Student> existing = findById(updatedStudent.getId());
        if (!existing.isPresent()) {
            return false;
        }

        Student student = existing.get();
        student.setFullName(updatedStudent.getFullName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());
        student.setAge(updatedStudent.getAge());
        return true;
    }

    @Override
    public boolean deleteById(int id) {
        return students.removeIf(student -> student.getId() == id);
    }
}

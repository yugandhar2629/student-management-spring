package com.training.student.repository;

import java.util.List;
import java.util.Optional;
import com.training.student.model.Student;

public interface StudentRepository {
    boolean save(Student student);
    List<Student> findAll();
    Optional<Student> findById(int id);
    boolean update(Student student);
    boolean deleteById(int id);
}

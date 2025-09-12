package com.grades.studentservice.repository;

import com.grades.studentservice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByDepartment(String department);
    boolean existsById(Long id);  // ADD THIS METHOD
}
package com.grades.gradeservice.repository;

import com.grades.gradeservice.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudentId(Long studentId);
    List<Grade> findByCourse(String course);

    @Query("SELECT AVG(g.score) FROM Grade g WHERE g.studentId = :studentId")
    Double findAverageByStudentId(Long studentId);
}
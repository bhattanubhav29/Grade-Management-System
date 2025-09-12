package com.grades.gradeservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.grades.gradeservice.entity.Grade;
import com.grades.gradeservice.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/grades")
@CrossOrigin(origins = "*")
public class GradeController {

    @Autowired
    private GradeRepository gradeRepository;

    @PostMapping
    public ResponseEntity<?> addGrade(@RequestBody Grade grade) {
        try {
            // Basic validation
            if (grade.getStudentId() == null) {
                return ResponseEntity.badRequest().body("Student ID is required");
            }
            if (grade.getCourse() == null || grade.getCourse().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Course name is required");
            }
            if (grade.getScore() == null || grade.getScore() < 0 || grade.getScore() > 100) {
                return ResponseEntity.badRequest().body("Score must be between 0 and 100");
            }

            Grade savedGrade = gradeRepository.save(grade);
            return ResponseEntity.ok(savedGrade);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding grade: " + e.getMessage());
        }
    }

    @GetMapping("/student/{studentId}")
    public List<Grade> getStudentGrades(@PathVariable Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    @GetMapping("/student/{studentId}/average")
    public Double getStudentAverage(@PathVariable Long studentId) {
        return gradeRepository.findAverageByStudentId(studentId);
    }

    @GetMapping("/course/{courseName}")
    public List<Grade> getCourseGrades(@PathVariable String courseName) {
        return gradeRepository.findByCourse(courseName);
    }

    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<?> handleOptions() {
        return ResponseEntity.ok()
                .header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
                .header("Access-Control-Allow-Headers", "*")
                .build();
    }
}
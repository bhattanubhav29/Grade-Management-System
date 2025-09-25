package com.grades.gradeservice.controller;

import com.grades.gradeservice.dto.GradeDTO;
import com.grades.gradeservice.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grades")
@CrossOrigin(origins = "*")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @PostMapping
    public ResponseEntity<?> addGrade(@RequestBody GradeDTO dto) {
        try {
            if (dto.getStudentId() == null) return ResponseEntity.badRequest().body("Student ID is required");
            if (dto.getCourse() == null || dto.getCourse().trim().isEmpty()) return ResponseEntity.badRequest().body("Course name is required");
            if (dto.getScore() == null || dto.getScore() < 0 || dto.getScore() > 100) return ResponseEntity.badRequest().body("Score must be between 0 and 100");

            return ResponseEntity.ok(gradeService.addGrade(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding grade: " + e.getMessage());
        }
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<GradeDTO>> getStudentGrades(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(studentId));
    }

    @GetMapping("/student/{studentId}/average")
    public ResponseEntity<Double> getStudentAverage(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getStudentAverage(studentId));
    }

    @GetMapping("/course/{courseName}")
    public ResponseEntity<List<GradeDTO>> getCourseGrades(@PathVariable String courseName) {
        return ResponseEntity.ok(gradeService.getGradesByCourse(courseName));
    }
}

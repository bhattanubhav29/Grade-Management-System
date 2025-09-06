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
    public Grade addGrade(@RequestBody Grade grade) {
        return gradeRepository.save(grade);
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
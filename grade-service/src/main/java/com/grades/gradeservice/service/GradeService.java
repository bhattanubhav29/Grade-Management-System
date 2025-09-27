package com.grades.gradeservice.service;

import com.grades.gradeservice.dto.GradeDTO;
import com.grades.gradeservice.entity.Grade;
import com.grades.gradeservice.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    public GradeDTO addGrade(GradeDTO dto) {
        Grade grade = new Grade(dto.getStudentId(), dto.getCourse(), dto.getScore(), dto.getSemester());
        Grade saved = gradeRepository.save(grade);
        return new GradeDTO(saved.getStudentId(), saved.getCourse(), saved.getScore(), saved.getSemester());
    }

    public List<GradeDTO> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId)
                .stream()
                .map(g -> new GradeDTO(g.getStudentId(), g.getCourse(), g.getScore(), g.getSemester()))
                .collect(Collectors.toList());
    }

    public Double getStudentAverage(Long studentId) {
        return gradeRepository.findAverageByStudentId(studentId);
    }

    public List<GradeDTO> getGradesByCourse(String course) {
        return gradeRepository.findByCourse(course)
                .stream()
                .map(g -> new GradeDTO(g.getStudentId(), g.getCourse(), g.getScore(), g.getSemester()))
                .collect(Collectors.toList());
    }
}
package com.grades.gradeservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private String course;
    private Double score;
    private String semester;

    // Default constructor
    public Grade() {
    }

    // Parameterized constructor
    public Grade(Long studentId, String course, Double score, String semester) {
        this.studentId = studentId;
        this.course = course;
        this.score = score;
        this.semester = semester;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    // toString method
    @Override
    public String toString() {
        return "Grade{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", course='" + course + '\'' +
                ", score=" + score +
                ", semester='" + semester + '\'' +
                '}';
    }
}
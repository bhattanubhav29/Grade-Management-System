package com.grades.studentservice.service;

import com.grades.studentservice.dto.StudentDTO;
import com.grades.studentservice.entity.Student;
import com.grades.studentservice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(s -> new StudentDTO(s.getId(), s.getName(), s.getEmail(),
                        s.getDepartment(), null, s.getRole())) // Don't return password
                .collect(Collectors.toList());
    }

    public Optional<StudentDTO> getStudentById(Long id) {
        return studentRepository.findById(id)
                .map(s -> new StudentDTO(s.getId(), s.getName(), s.getEmail(),
                        s.getDepartment(), null, s.getRole()));
    }

    public StudentDTO createStudent(StudentDTO dto) {
        // Encode password before saving
        String encodedPassword = null;
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            encodedPassword = passwordEncoder.encode(dto.getPassword());
        } else {
            // Default password if not provided
            encodedPassword = passwordEncoder.encode("password123");
        }

        // Set default role if not provided
        String role = dto.getRole();
        if (role == null || role.isEmpty()) {
            role = "ROLE_STUDENT";
        } else if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        Student student = new Student(dto.getId(), dto.getName(), dto.getEmail(),
                dto.getDepartment(), encodedPassword, role);
        Student saved = studentRepository.save(student);

        // Return DTO without password
        return new StudentDTO(saved.getId(), saved.getName(), saved.getEmail(),
                saved.getDepartment(), null, saved.getRole());
    }

    public List<StudentDTO> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department)
                .stream()
                .map(s -> new StudentDTO(s.getId(), s.getName(), s.getEmail(),
                        s.getDepartment(), null, s.getRole()))
                .collect(Collectors.toList());
    }

    // Verify login credentials
    public boolean verifyCredentials(Long studentId, String password) {
        System.out.println("🔐 Verifying credentials for student ID: " + studentId);

        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            System.out.println("❌ Student not found: " + studentId);
            return false;
        }

        Student student = studentOpt.get();

        // Check if password is set
        if (student.getPassword() == null || student.getPassword().isEmpty()) {
            System.out.println("❌ Password not set for student: " + studentId);
            return false;
        }

        boolean matches = passwordEncoder.matches(password, student.getPassword());
        System.out.println("🔑 Password match result: " + matches);

        return matches;
    }

    // Get user role for authentication
    public String getUserRole(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isPresent()) {
            String role = studentOpt.get().getRole();
            System.out.println("👤 Role for student " + studentId + ": " + role);
            return role;
        }
        System.out.println("❌ Student not found for role lookup: " + studentId);
        return "ROLE_STUDENT"; // Default role
    }
}
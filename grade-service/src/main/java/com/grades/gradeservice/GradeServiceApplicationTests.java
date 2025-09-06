package com.grades.gradeservice;

public class GradeServiceApplicationTests {

    public static void main(String[] args) {
        try {
            // Test that application can start
            GradeServiceApplication.main(new String[]{});
            System.out.println("✅ Test PASSED: Application started successfully!");
        } catch (Exception e) {
            System.out.println("❌ Test FAILED: " + e.getMessage());
        }
    }
}
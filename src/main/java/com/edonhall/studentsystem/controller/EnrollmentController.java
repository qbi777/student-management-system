package com.edonhall.studentsystem.controller;

import com.edonhall.studentsystem.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    /**
     * Enroll a student into a course
     * Example:
     * POST /api/enrollments?studentId=1&courseId=2
     */
    @PostMapping
    public ResponseEntity<String> enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {

        enrollmentService.enrollStudent(studentId, courseId);

        return ResponseEntity.ok("Student enrolled successfully");
    }
}

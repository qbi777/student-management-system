package com.edonhall.studentsystem.service.impl;

import com.edonhall.studentsystem.entity.Course;
import com.edonhall.studentsystem.entity.Enrollment;
import com.edonhall.studentsystem.entity.Student;
import com.edonhall.studentsystem.repository.CourseRepository;
import com.edonhall.studentsystem.repository.EnrollmentRepository;
import com.edonhall.studentsystem.repository.StudentRepository;
import com.edonhall.studentsystem.service.EnrollmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentServiceImpl(StudentRepository studentRepository,
                                 CourseRepository courseRepository,
                                 EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public void enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setStatus("ENROLLED");

        enrollmentRepository.save(enrollment);
    }
}

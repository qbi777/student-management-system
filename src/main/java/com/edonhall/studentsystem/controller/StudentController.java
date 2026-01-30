package com.edonhall.studentsystem.controller;

import com.edonhall.studentsystem.entity.Student;
import com.edonhall.studentsystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/department/{deptId}")
    public List<Student> getStudentsByDepartment(@PathVariable Long deptId) {
        return studentService.getStudentsByDepartment(deptId);
    }
}

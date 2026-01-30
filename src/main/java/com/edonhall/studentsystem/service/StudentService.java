package com.edonhall.studentsystem.service;

import com.edonhall.studentsystem.entity.Student;
import java.util.List;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    List<Student> getStudentsByDepartment(Long departmentId);
}

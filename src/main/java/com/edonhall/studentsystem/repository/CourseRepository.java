package com.edonhall.studentsystem.repository;

import com.edonhall.studentsystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}

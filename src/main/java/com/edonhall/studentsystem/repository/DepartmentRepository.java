package com.edonhall.studentsystem.repository;

import com.edonhall.studentsystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}

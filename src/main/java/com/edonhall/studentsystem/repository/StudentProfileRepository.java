package com.edonhall.studentsystem.repository;

import com.edonhall.studentsystem.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
}

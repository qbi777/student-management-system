package com.edonhall.studentsystem.service.impl;

import com.edonhall.studentsystem.entity.Department;
import com.edonhall.studentsystem.repository.DepartmentRepository;
import com.edonhall.studentsystem.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }
}

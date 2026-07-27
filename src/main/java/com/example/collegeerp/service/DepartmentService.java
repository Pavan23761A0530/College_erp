package com.example.collegeerp.service;

import java.util.List;
import java.util.Optional;

import com.example.collegeerp.entity.Department;

public interface DepartmentService {

    Department saveDepartment(Department department);

    List<Department> getAllDepartments();

    Optional<Department> getDepartmentById(Long id);

    Department updateDepartment(Department department);

    void deleteDepartment(Long id);

    boolean existsByDepartmentCode(String departmentCode);

}
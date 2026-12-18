package com.doj0.employee_and_department_management.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.doj0.employee_and_department_management.domain.model.Department;
import com.doj0.employee_and_department_management.dto.department.request.DepartmentSearchRequest;
import com.doj0.employee_and_department_management.dto.department.request.RegisterDepartmentRequest;
import com.doj0.employee_and_department_management.dto.department.request.UpdateDepartmentRequest;
import com.doj0.employee_and_department_management.mapper.DepartmentMapper;
import com.doj0.employee_and_department_management.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public Page<Department> getDepartments(
        DepartmentSearchRequest request
    ) {
        return null;
    }

    public List<Department> getAllDepartments() {
        return null;
    }

    public Department getDepartmentById(UUID id) {
        return null;
    }

    public Department registerDepartment(
        RegisterDepartmentRequest request
    ) {
        return null;
    }

    public Department updateDepartment(
        UUID id, 
        UpdateDepartmentRequest request
    ) {
        return null;
    }

    public void deleteDepartment(UUID id) {}

}

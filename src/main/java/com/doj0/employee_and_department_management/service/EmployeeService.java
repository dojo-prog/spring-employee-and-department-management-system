package com.doj0.employee_and_department_management.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.doj0.employee_and_department_management.domain.model.Employee;
import com.doj0.employee_and_department_management.dto.employee.request.EmployeeSearchRequest;
import com.doj0.employee_and_department_management.dto.employee.request.RegisterEmployeeRequest;
import com.doj0.employee_and_department_management.dto.employee.request.UpdateEmployeeRequest;
import com.doj0.employee_and_department_management.mapper.EmployeeMapper;
import com.doj0.employee_and_department_management.repository.DepartmentRepository;
import com.doj0.employee_and_department_management.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    private final EmployeeMapper employeeMapper; 

    public List<Employee> getEmployees(
        EmployeeSearchRequest request
    ) {
        return null;
    }

    public List<Employee> getAllEmployees() {
        return null;
    }

    public Employee getEmployeeById(UUID id) {
        return null; 
    }

    public Employee registerEmployee(
        RegisterEmployeeRequest request
    ) {
        return null;
    }

    public Employee updateEmployee(
        UUID id,
        UpdateEmployeeRequest request 
    ) {
        return null;
    }

    public void deleteEmployee(
        UUID id
    ) {}
}

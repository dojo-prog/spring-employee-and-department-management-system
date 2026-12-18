package com.doj0.employee_and_department_management.mapper;

import org.springframework.stereotype.Component;

import com.doj0.employee_and_department_management.domain.model.Department;
import com.doj0.employee_and_department_management.domain.model.Employee;
import com.doj0.employee_and_department_management.dto.employee.request.RegisterEmployeeRequest;
import com.doj0.employee_and_department_management.dto.employee.response.EmployeeReference;
import com.doj0.employee_and_department_management.dto.employee.response.EmployeeResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeeMapper {

    private final DepartmentMapper departmentMapper;

    public Employee toEntity(
        RegisterEmployeeRequest dto,
        Department department
    ) {
        Employee employee = new Employee();

        employee.setDepartment(department);

        employee.setFirstName(dto.getFirstName().trim());
        employee.setLastName(dto.getLastName().trim());
        employee.setEmail(dto.getEmail().trim().toLowerCase());
        employee.setPhoneNumber(dto.getPhoneNumber().trim());
        employee.setJobTitle(dto.getJobTitle().trim());
        employee.setEmploymentType(dto.getEmploymentType());
        employee.setStatus(dto.getStatus());
        employee.setHireDate(dto.getHireDate());
    
        return employee;
    }

    public EmployeeResponse toResponse(
        Employee employee
    ) {
        if (employee == null) return null;

        return new EmployeeResponse(
            employee.getId(),
            departmentMapper.toReference(employee.getDepartment()),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail(),
            employee.getPhoneNumber(),
            employee.getJobTitle(),
            employee.getEmploymentType(),
            employee.getStatus(),
            employee.getHireDate(),
            employee.getCreatedAt(),
            employee.getUpdatedAt()
        );
    }

    public EmployeeReference toReference(
        Employee employee
    ) {
        if (employee == null) return null;

        return new EmployeeReference(
            employee.getId(),
            departmentMapper.toReference(employee.getDepartment()),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail(),
            employee.getPhoneNumber(),
            employee.getJobTitle(),
            employee.getEmploymentType(),
            employee.getStatus(),
            employee.getHireDate()
        );
    }
}

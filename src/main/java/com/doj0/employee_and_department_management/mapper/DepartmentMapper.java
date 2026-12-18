package com.doj0.employee_and_department_management.mapper;

import org.springframework.stereotype.Component;

import com.doj0.employee_and_department_management.domain.model.Department;
import com.doj0.employee_and_department_management.dto.department.request.RegisterDepartmentRequest;
import com.doj0.employee_and_department_management.dto.department.response.DepartmentReference;
import com.doj0.employee_and_department_management.dto.department.response.DepartmentResponse;

@Component
public class DepartmentMapper {

    public Department toEntity(
        RegisterDepartmentRequest dto
    ) {
        Department department = new Department();

        department.setName(dto.getName().trim());
        department.setDescription(dto.getDescription().trim());
        department.setLocation(dto.getLocation().trim());

        return department;
    }

    public DepartmentResponse toResponse(
        Department department
    ) {
        if (department == null) return null;

        return new DepartmentResponse(
            department.getId(),
            department.getName(),
            department.getCode(),
            department.getDescription(),
            department.getLocation(),
            department.getCreatedAt(),
            department.getUpdatedAt()
        );
    }

    public DepartmentReference toReference(
        Department department
    ) {
        if (department == null) return null;

        return new DepartmentReference(
            department.getId(),
            department.getName(),
            department.getCode(),
            department.getDescription(),
            department.getLocation()
        );
    }

}

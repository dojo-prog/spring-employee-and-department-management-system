package com.doj0.employee_and_department_management.dto.department.response;

public record DepartmentReference(
    String name,
    String code, 
    String description, 
    String location
) {}
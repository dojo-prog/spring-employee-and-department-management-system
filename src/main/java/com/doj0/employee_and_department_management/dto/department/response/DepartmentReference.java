package com.doj0.employee_and_department_management.dto.department.response;

import java.util.UUID;

public record DepartmentReference(
    UUID id,
    String name,
    String code, 
    String description, 
    String location
) {}
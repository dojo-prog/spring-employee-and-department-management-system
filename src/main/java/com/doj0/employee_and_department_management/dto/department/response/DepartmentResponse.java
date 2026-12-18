package com.doj0.employee_and_department_management.dto.department.response;

import java.time.Instant;
import java.util.UUID;

public record DepartmentResponse(
    UUID id, 
    String name,
    String code, 
    String description, 
    String location,
    Instant createdAt, 
    Instant updatedAt
) {}

package com.doj0.employee_and_department_management.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
    LocalDateTime timesatamp,
    int status, 
    String error, 
    String message, 
    String path
) {}

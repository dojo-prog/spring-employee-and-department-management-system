package com.doj0.employee_and_department_management.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.doj0.employee_and_department_management.dto.ErrorResponse;
import com.doj0.employee_and_department_management.exception.custom.DepartmentNotFoundException;
import com.doj0.employee_and_department_management.exception.custom.DuplicateDepartmentException;
import com.doj0.employee_and_department_management.exception.custom.DuplicateEmployeeException;
import com.doj0.employee_and_department_management.exception.custom.EmployeeNotFoundException;
import com.doj0.employee_and_department_management.exception.custom.InvalidEmployeeStatusException;
import com.doj0.employee_and_department_management.exception.custom.InvalidEmploymentTypeException;
import com.doj0.employee_and_department_management.exception.db.DatabaseExceptionTranslator;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHanlder {

    private final DatabaseExceptionTranslator dbExTranslator;

    // Deparment Custom Exceptions

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDepartmentNotFoundException(
        DepartmentNotFoundException ex, 
        HttpServletRequest request
    ) {

        return sendErrorResponse(ex, HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(DuplicateDepartmentException.class) 
    public ResponseEntity<ErrorResponse> handleDuplicateDepartmentException(
        DuplicateDepartmentException ex, 
        HttpServletRequest request
    ) { 

        return sendErrorResponse(ex, HttpStatus.CONFLICT, request);
    }

    // Employee Custom Exceptions

    @ExceptionHandler(EmployeeNotFoundException.class) 
    public ResponseEntity<ErrorResponse> handleEmployeeNotFoundException(
        EmployeeNotFoundException ex, 
        HttpServletRequest request
    ) {

        return sendErrorResponse(ex, HttpStatus.NOT_FOUND, request);
    } 

    @ExceptionHandler(DuplicateEmployeeException.class) 
    public ResponseEntity<ErrorResponse> handleDuplicateEmployeeException(
        DuplicateEmployeeException ex, 
        HttpServletRequest request
    ) {
        
        return sendErrorResponse(ex, HttpStatus.CONFLICT, request);
    } 

    @ExceptionHandler(InvalidEmploymentTypeException.class) 
    public ResponseEntity<ErrorResponse> handleInvalidEmploymentTypeException(
        InvalidEmploymentTypeException ex, 
        HttpServletRequest request
    ) {
        
        return sendErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
    } 

    @ExceptionHandler(InvalidEmployeeStatusException.class) 
    public ResponseEntity<ErrorResponse> handleInvalidEmployeeStatusException(
        InvalidEmployeeStatusException ex, 
        HttpServletRequest request
    ) {
        
        return sendErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
    } 

    // Database Exception Handler

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseException(
        DataIntegrityViolationException ex, 
        HttpServletRequest request
    ) { 

        RuntimeException translated = dbExTranslator.translate(ex);

        return sendErrorResponse(translated, HttpStatus.BAD_REQUEST, request);
    }

    // Validation Exception Handler

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
        MethodArgumentNotValidException ex, 
        HttpServletRequest request
    ) {

        HttpStatus status = HttpStatus.BAD_REQUEST;

        String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error ->
                error.getField() + ": " + error.getDefaultMessage()
            )
            .collect(Collectors.joining());

        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            message,
            request.getRequestURI()
        );
        
        return ResponseEntity.status(status).body(error);
    }

    // Helper

    private ResponseEntity<ErrorResponse> sendErrorResponse(
        RuntimeException ex, 
        HttpStatus status,
        HttpServletRequest request
    ) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }
}

package com.doj0.employee_and_department_management.exception.db;

import org.postgresql.util.PSQLException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import com.doj0.employee_and_department_management.exception.custom.DuplicateDepartmentException;
import com.doj0.employee_and_department_management.exception.custom.DuplicateEmployeeException;
import com.doj0.employee_and_department_management.exception.custom.InvalidEmployeeStatusException;
import com.doj0.employee_and_department_management.exception.custom.InvalidEmploymentTypeException;

@Component
public class DatabaseExceptionTranslator {

    public RuntimeException translate(
        DataIntegrityViolationException ex
    ) {
        
        Throwable cause = ex.getMostSpecificCause();

        if (cause instanceof PSQLException psqlException) {

            String constraint = psqlException   
                .getServerErrorMessage()
                .getConstraint(); 

            return switch (constraint != null ? constraint : "") {
                // Department Exceptions
                
                case "uk_deparment_name" ->
                    new DuplicateDepartmentException(
                        "A department with this name already exists"
                    ); 

                case "uk_deparment_code" ->
                    new DuplicateDepartmentException(
                        "A department with this code already exists"
                    ); 

                // Employee Exception

                case "uk_employee_email" ->
                    new DuplicateEmployeeException(
                        "An employee with this email"
                    );
                
                case "chk_employee_employment_type" ->
                    new InvalidEmploymentTypeException();
                    
                case "chk_employee_status" ->
                    new InvalidEmployeeStatusException();
                

                default -> 
                    new RuntimeException(
                        "A database constraint was violated"
                    );
            };
        }
        
        return new RuntimeException(
            "A database constraint was violated"
        );
    }
}

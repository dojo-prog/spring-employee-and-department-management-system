package com.doj0.employee_and_department_management.exception.custom;

public class InvalidEmployeeStatusException 
    extends RuntimeException {

    public InvalidEmployeeStatusException() {
        super(
            "Invalid employee status"
        );
    }
}

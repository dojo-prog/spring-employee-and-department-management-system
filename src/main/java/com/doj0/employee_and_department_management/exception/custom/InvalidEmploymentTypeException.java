package com.doj0.employee_and_department_management.exception.custom;

public class InvalidEmploymentTypeException
    extends RuntimeException {

    public InvalidEmploymentTypeException() {
        super(
            "Invalid employment type"
        );
    }
}

package com.doj0.employee_and_department_management.specification;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.employee_and_department_management.domain.enums.main.EmployeeStatus;
import com.doj0.employee_and_department_management.domain.enums.main.EmploymentType;
import com.doj0.employee_and_department_management.domain.model.Employee;

public class EmployeeSpecification {

    public static Specification<Employee> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            String pattern = "%" + keyword.toLowerCase() + "%";

            return cb.or(
                cb.like(cb.lower(root.get("firstName")), pattern),
                cb.like(cb.lower(root.get("lastName")), pattern),
                cb.like(cb.lower(root.get("email")), pattern)
            );
        };
    }

    public static Specification<Employee> belongsToDepartment(UUID id) {
        return (root, query, cb) -> 
            cb.equal(root.get("department").get("id"), id);
    }

    public static Specification<Employee> belongsToEmploymentType(EmploymentType type) {
        return (root, query, cb) -> cb.equal(root.get("employmentType"), type);
    }

    public static Specification<Employee> belongsToStatus(EmployeeStatus status) {
        return (root, query, cb) -> cb.equal(root.get("employeeStatus"), status);
    }

    public static Specification<Employee> hireDateFrom(LocalDate date) {
        return (root, query, cb) -> 
            cb.greaterThanOrEqualTo(root.get("hireDate"), date);
    }

    public static Specification<Employee> hireDateTo(LocalDate date) {
        return (root, query, cb) -> 
            cb.lessThanOrEqualTo(root.get("hireDate"), date);
    }
}

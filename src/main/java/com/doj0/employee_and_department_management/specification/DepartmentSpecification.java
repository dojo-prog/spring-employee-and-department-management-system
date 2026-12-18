package com.doj0.employee_and_department_management.specification;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.employee_and_department_management.domain.model.Department;

public class DepartmentSpecification {

    public static Specification<Department> hasKeyword(String keyword) {
        return (root, query, cb) -> 
            cb.like(cb.lower(
                root.get("name")), 
                "%" + keyword.toLowerCase() + "%"
            );
    }

}

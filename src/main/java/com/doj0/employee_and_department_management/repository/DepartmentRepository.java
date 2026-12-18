package com.doj0.employee_and_department_management.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.employee_and_department_management.domain.model.Department;

public interface DepartmentRepository
    extends JpaRepository<Department, UUID>,
    JpaSpecificationExecutor<Department> {

    boolean existsByName(String name);

    boolean existsByCode(String code);

    boolean existsByNameNotId(String name); 
}

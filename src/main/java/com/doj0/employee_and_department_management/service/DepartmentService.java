package com.doj0.employee_and_department_management.service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.employee_and_department_management.domain.model.Department;
import com.doj0.employee_and_department_management.dto.department.request.DepartmentSearchRequest;
import com.doj0.employee_and_department_management.dto.department.request.RegisterDepartmentRequest;
import com.doj0.employee_and_department_management.dto.department.request.UpdateDepartmentRequest;
import com.doj0.employee_and_department_management.exception.custom.DepartmentNotFoundException;
import com.doj0.employee_and_department_management.exception.custom.DuplicateDepartmentException;
import com.doj0.employee_and_department_management.mapper.DepartmentMapper;
import com.doj0.employee_and_department_management.repository.DepartmentRepository;
import com.doj0.employee_and_department_management.specification.DepartmentSpecification;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public Page<Department> getDepartments(
        DepartmentSearchRequest request
    ) {
        Specification<Department> spec = 
            (root, query, cb) -> cb.conjunction();

        if (request.getKeyword() != null &&
            !request.getKeyword().isBlank()
        ) {
            spec = spec.and(
                DepartmentSpecification.hasKeyword(
                    request.getKeyword()
                )
            );
        }

        Pageable pageable = PageRequest.of(
            request.getPage(), 
            request.getSize(),
            Sort.by(
                request.getDirection(),
                request.getSortBy().getField()
            )
        );

        return departmentRepository.findAll(pageable);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(UUID id) {
        return departmentRepository.findById(id)
            .orElseThrow(() -> 
                new DepartmentNotFoundException()
            );
    }

    @Transactional
    public Department registerDepartment(
        RegisterDepartmentRequest request
    ) {
        if (departmentRepository.existsByNameIgnoreCase(
            request.getName().trim()
        )) {
            throw new DuplicateDepartmentException(
                "A department with this name already exists"
            );
        }

        Department department = departmentMapper.toEntity(request);

        department.setCode(generateCode(department.getName()));

        return departmentRepository.save(department);
    }

    @Transactional
    public Department updateDepartment(
        UUID id, 
        UpdateDepartmentRequest request
    ) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() ->
                new DepartmentNotFoundException()
            );

        if (departmentRepository.existsByNameIgnoreCaseAndIdNot(
            request.getName().trim(),
            id
        )) {
            throw new DuplicateDepartmentException(
                "A department with this name already exists"
            );
        }

        department.setName(request.getName().trim());
        department.setDescription(request.getDescription().trim());
        department.setLocation(request.getLocation().trim());

        return departmentRepository.save(department);
    }


    public void deleteDepartment(UUID id) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() ->
                new DepartmentNotFoundException()
            );

        departmentRepository.delete(department);
    }

    // Helpers

    private String generateCode(String name) {
        String baseCode = name.trim()
            .replaceAll("[^a-zA-Z0-9]", "")
            .toUpperCase(Locale.ROOT);

        baseCode = baseCode.substring(
            0, Math.min(baseCode.length(), 3)
        );

        String code = baseCode;
        int suffix = 1;

        while (departmentRepository.existsByCode(code)) {
            code = baseCode + String.format("%03d", suffix++);
        }

        return code;
    }
}

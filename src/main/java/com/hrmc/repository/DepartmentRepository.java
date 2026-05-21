package com.hrmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrmc.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByDepartmentName(String departmentName);
}
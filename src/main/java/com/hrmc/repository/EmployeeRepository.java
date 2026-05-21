package com.hrmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrmc.entity.Employee;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    Optional<Employee> findByEmail(String email);
}
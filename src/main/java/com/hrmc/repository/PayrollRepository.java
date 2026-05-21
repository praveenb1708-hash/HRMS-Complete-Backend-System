package com.hrmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrmc.entity.Payroll;

import java.util.List;
import java.util.Optional;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmployeeId(Long employeeId);

    Optional<Payroll> findByEmployeeIdAndMonthAndYear(
            Long employeeId,
            Integer month,
            Integer year
    );
}
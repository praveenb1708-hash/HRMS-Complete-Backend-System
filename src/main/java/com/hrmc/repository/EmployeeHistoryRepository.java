package com.hrmc.repository;

import com.hrmc.entity.EmployeeHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeHistoryRepository extends JpaRepository<EmployeeHistory, Long> {

    @Query("SELECT eh FROM EmployeeHistory eh JOIN FETCH eh.employee WHERE eh.employee.id = :employeeId")
    List<EmployeeHistory> findByEmployeeId(Long employeeId);
}
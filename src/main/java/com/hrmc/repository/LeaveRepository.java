package com.hrmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrmc.entity.LeaveRequest;

import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeId(Long employeeId);
}
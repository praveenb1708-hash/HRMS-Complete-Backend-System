package com.hrmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrmc.entity.Attendance;
import com.hrmc.entity.Employee;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEmployee(Employee employee);

    List<Attendance> findByEmployeeId(Long employeeId);

    boolean existsByEmployeeAndAttendanceDate(Employee employee, LocalDate attendanceDate);

    List<Attendance> findByEmployeeIdAndAttendanceDateBetween(
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate
    );
}
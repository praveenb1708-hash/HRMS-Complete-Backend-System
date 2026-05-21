package com.hrmc.service.impl;

import com.hrmc.dto.request.AttendanceRequest;
import com.hrmc.dto.response.AttendanceResponse;
import com.hrmc.entity.Attendance;
import com.hrmc.entity.Employee;
import com.hrmc.enums.AttendanceStatus;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.AttendanceRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.service.AttendanceService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private static final Logger logger =
            LoggerFactory.getLogger(AttendanceServiceImpl.class);

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public AttendanceResponse markAttendance(AttendanceRequest request) {

        logger.info("Marking attendance for employee id: {}", request.getEmployeeId());

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> {
                    logger.error("Employee not found with id: {}", request.getEmployeeId());
                    return new ResourceNotFoundException("Employee not found");
                });

        if (attendanceRepository.existsByEmployeeAndAttendanceDate(
                employee,
                request.getAttendanceDate()
        )) {
            logger.warn("Duplicate attendance attempt for employee id: {}", request.getEmployeeId());
            throw new DuplicateResourceException("Attendance already marked");
        }

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .attendanceDate(request.getAttendanceDate())
                .status(AttendanceStatus.valueOf(request.getStatus().toUpperCase()))
                .build();

        Attendance savedAttendance = attendanceRepository.save(attendance);

        logger.info("Attendance marked successfully with id: {}", savedAttendance.getId());

        AttendanceResponse response = new AttendanceResponse();
        response.setId(savedAttendance.getId());
        response.setAttendanceDate(savedAttendance.getAttendanceDate());
        response.setStatus(savedAttendance.getStatus().name());
        response.setEmployeeName(
                employee.getFirstName() + " " + employee.getLastName()
        );

        return response;
    }

    @Override
    public List<AttendanceResponse> getAttendanceByEmployee(Long employeeId) {

        logger.info("Fetching attendance for employee id: {}", employeeId);

        return attendanceRepository.findByEmployeeId(employeeId)
                .stream()
                .map(attendance -> {
                    AttendanceResponse response = new AttendanceResponse();

                    response.setId(attendance.getId());
                    response.setAttendanceDate(attendance.getAttendanceDate());
                    response.setStatus(attendance.getStatus().name());
                    response.setEmployeeName(
                            attendance.getEmployee().getFirstName() + " " +
                            attendance.getEmployee().getLastName()
                    );

                    return response;
                })
                .toList();
    }

    @Override
    public List<AttendanceResponse> getAllAttendance() {

        logger.info("Fetching all attendance records");

        return attendanceRepository.findAll()
                .stream()
                .map(attendance -> {
                    AttendanceResponse response = new AttendanceResponse();

                    response.setId(attendance.getId());
                    response.setAttendanceDate(attendance.getAttendanceDate());
                    response.setStatus(attendance.getStatus().name());
                    response.setEmployeeName(
                            attendance.getEmployee().getFirstName() + " " +
                            attendance.getEmployee().getLastName()
                    );

                    return response;
                })
                .toList();
    }

    @Override
    public void deleteAttendance(Long id) {

        logger.warn("Deleting attendance record with id: {}", id);

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Attendance not found with id: {}", id);
                    return new ResourceNotFoundException("Attendance not found");
                });

        attendanceRepository.delete(attendance);

        logger.info("Attendance deleted successfully with id: {}", id);
    }
}
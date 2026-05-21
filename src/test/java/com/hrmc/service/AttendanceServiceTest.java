package com.hrmc.service;

import com.hrmc.dto.request.AttendanceRequest;
import com.hrmc.entity.Attendance;
import com.hrmc.entity.Employee;
import com.hrmc.enums.AttendanceStatus;
import com.hrmc.repository.AttendanceRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.service.impl.AttendanceServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock
    private AttendanceRepository attendanceRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private AttendanceServiceImpl attendanceService;

    @Test
    void markAttendance_ShouldWork() {

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .build();

        Attendance attendance = Attendance.builder()
                .id(1L)
                .employee(employee)
                .attendanceDate(LocalDate.now())
                .status(AttendanceStatus.PRESENT)
                .build();

        AttendanceRequest request = new AttendanceRequest();
        request.setEmployeeId(1L);
        request.setAttendanceDate(LocalDate.now());
        request.setStatus("PRESENT");

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(attendanceRepository.existsByEmployeeAndAttendanceDate(any(), any()))
                .thenReturn(false);

        when(attendanceRepository.save(any(Attendance.class)))
                .thenReturn(attendance);

        assertDoesNotThrow(() -> attendanceService.markAttendance(request));
    }
}
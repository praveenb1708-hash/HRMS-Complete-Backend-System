package com.hrmc.service;

import com.hrmc.dto.request.PayrollRequest;
import com.hrmc.entity.Employee;
import com.hrmc.entity.Payroll;
import com.hrmc.repository.AttendanceRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.repository.PayrollRepository;
import com.hrmc.service.impl.PayrollServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PayrollServiceTest {

    @Mock
    private PayrollRepository payrollRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private AttendanceRepository attendanceRepository;

    @InjectMocks
    private PayrollServiceImpl payrollService;

    @Test
    void generatePayroll_ShouldWork() {

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .salary(50000.0)
                .build();

        Payroll payroll = Payroll.builder()
                .id(1L)
                .employee(employee)
                .month(5)
                .year(2026)
                .baseSalary(50000.0)
                .calculatedSalary(0.0)
                .build();

        PayrollRequest request = new PayrollRequest();
        request.setEmployeeId(1L);
        request.setMonth(5);
        request.setYear(2026);

        when(payrollRepository.findByEmployeeIdAndMonthAndYear(1L, 5, 2026))
                .thenReturn(Optional.empty());

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(attendanceRepository.findByEmployeeIdAndAttendanceDateBetween(
                anyLong(), any(), any()
        )).thenReturn(Collections.emptyList());

        when(payrollRepository.save(any(Payroll.class)))
                .thenReturn(payroll);

        assertDoesNotThrow(() -> payrollService.generatePayroll(request));
    }
}
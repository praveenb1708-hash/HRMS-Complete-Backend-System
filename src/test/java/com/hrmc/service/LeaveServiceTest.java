package com.hrmc.service;

import com.hrmc.dto.request.LeaveRequestDto;
import com.hrmc.entity.Employee;
import com.hrmc.entity.LeaveRequest;
import com.hrmc.enums.LeaveStatus;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.repository.LeaveRepository;
import com.hrmc.service.impl.LeaveServiceImpl;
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
class LeaveServiceTest {

    @Mock
    private LeaveRepository leaveRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private LeaveServiceImpl leaveService;

    @Test
    void applyLeave_ShouldWork() {

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .build();

        LeaveRequest savedLeave = LeaveRequest.builder()
                .id(1L)
                .employee(employee)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(2))
                .reason("Personal")
                .status(LeaveStatus.PENDING)
                .build();

        LeaveRequestDto request = new LeaveRequestDto();
        request.setEmployeeId(1L);
        request.setStartDate(LocalDate.now());
        request.setEndDate(LocalDate.now().plusDays(2));
        request.setReason("Personal");

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(leaveRepository.save(any(LeaveRequest.class)))
                .thenReturn(savedLeave);

        assertDoesNotThrow(() -> leaveService.applyLeave(request));
    }
}
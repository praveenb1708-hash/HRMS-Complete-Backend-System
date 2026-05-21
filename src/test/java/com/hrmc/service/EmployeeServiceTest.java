package com.hrmc.service;

import com.hrmc.dto.request.EmployeeCreateRequest;
import com.hrmc.dto.response.EmployeeResponse;
import com.hrmc.entity.Department;
import com.hrmc.entity.Employee;
import com.hrmc.enums.EmploymentStatus;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.repository.DepartmentRepository;
import com.hrmc.repository.EmployeeHistoryRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeHistoryRepository employeeHistoryRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void createEmployee_ShouldCreateSuccessfully() {

        EmployeeCreateRequest request = new EmployeeCreateRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john@gmail.com");
        request.setPhone("9876543210");
        request.setDesignation("Developer");
        request.setSalary(50000.0);
        request.setDepartmentId(1L);

        Department department = Department.builder()
                .id(1L)
                .departmentName("IT")
                .build();

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john@gmail.com")
                .phone("9876543210")
                .designation("Developer")
                .salary(50000.0)
                .employmentStatus(EmploymentStatus.ACTIVE)
                .department(department)
                .build();

        EmployeeResponse response = new EmployeeResponse();

        when(employeeRepository.existsByEmail(anyString())).thenReturn(false);
        when(employeeRepository.existsByPhone(anyString())).thenReturn(false);
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        when(modelMapper.map(any(Employee.class), eq(EmployeeResponse.class)))
                .thenReturn(response);

        assertDoesNotThrow(() -> employeeService.createEmployee(request));
    }

    @Test
    void createEmployee_ShouldThrowDuplicateEmailException() {

        EmployeeCreateRequest request = new EmployeeCreateRequest();
        request.setEmail("john@gmail.com");

        when(employeeRepository.existsByEmail(anyString())).thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> employeeService.createEmployee(request)
        );
    }
}
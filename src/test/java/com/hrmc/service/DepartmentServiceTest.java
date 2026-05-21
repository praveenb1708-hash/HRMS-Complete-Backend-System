package com.hrmc.service;

import com.hrmc.dto.request.DepartmentRequest;
import com.hrmc.entity.Department;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.repository.DepartmentRepository;
import com.hrmc.service.impl.DepartmentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    @Test
    void createDepartment_ShouldCreateSuccessfully() {
        DepartmentRequest request = new DepartmentRequest();
        request.setDepartmentName("IT");

        Department department = Department.builder()
                .id(1L)
                .departmentName("IT")
                .build();

        when(departmentRepository.existsByDepartmentName("IT")).thenReturn(false);
        when(departmentRepository.save(any(Department.class))).thenReturn(department);

        assertDoesNotThrow(() -> departmentService.createDepartment(request));
    }

    @Test
    void createDepartment_ShouldThrowDuplicateException() {
        DepartmentRequest request = new DepartmentRequest();
        request.setDepartmentName("IT");

        when(departmentRepository.existsByDepartmentName("IT")).thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> departmentService.createDepartment(request)
        );
    }
}
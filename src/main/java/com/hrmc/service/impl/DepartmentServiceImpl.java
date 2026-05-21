package com.hrmc.service.impl;

import com.hrmc.dto.request.DepartmentRequest;
import com.hrmc.dto.response.DepartmentResponse;
import com.hrmc.entity.Department;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.DepartmentRepository;
import com.hrmc.service.DepartmentService;

import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    private static final Logger logger =
            LoggerFactory.getLogger(DepartmentServiceImpl.class);

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {

        logger.info("Creating department: {}", request.getDepartmentName());

        if (departmentRepository.existsByDepartmentName(request.getDepartmentName())) {
            logger.warn("Duplicate department creation attempt: {}", request.getDepartmentName());
            throw new DuplicateResourceException("Department already exists");
        }

        Department department = Department.builder()
                .departmentName(request.getDepartmentName())
                .build();

        Department savedDepartment = departmentRepository.save(department);

        logger.info("Department created successfully with id: {}", savedDepartment.getId());

        return modelMapper.map(savedDepartment, DepartmentResponse.class);
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {

        logger.info("Fetching department with id: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Department not found with id: {}", id);
                    return new ResourceNotFoundException("Department not found");
                });

        return modelMapper.map(department, DepartmentResponse.class);
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {

        logger.info("Fetching all departments");

        return departmentRepository.findAll()
                .stream()
                .map(department ->
                        modelMapper.map(department, DepartmentResponse.class))
                .toList();
    }

    @Override
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {

        logger.info("Updating department id: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Department not found for update with id: {}", id);
                    return new ResourceNotFoundException("Department not found");
                });

        department.setDepartmentName(request.getDepartmentName());

        Department updatedDepartment = departmentRepository.save(department);

        logger.info("Department updated successfully with id: {}", updatedDepartment.getId());

        return modelMapper.map(updatedDepartment, DepartmentResponse.class);
    }

    @Override
    public void deleteDepartment(Long id) {

        logger.warn("Deleting department with id: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Department not found for delete with id: {}", id);
                    return new ResourceNotFoundException("Department not found");
                });

        departmentRepository.delete(department);

        logger.info("Department deleted successfully with id: {}", id);
    }
}
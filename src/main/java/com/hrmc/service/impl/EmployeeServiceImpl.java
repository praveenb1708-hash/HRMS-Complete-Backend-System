package com.hrmc.service.impl;

import com.hrmc.dto.request.EmployeeCreateRequest;
import com.hrmc.dto.request.EmployeeUpdateRequest;
import com.hrmc.dto.response.EmployeeHistoryResponse;
import com.hrmc.dto.response.EmployeeResponse;
import com.hrmc.entity.Department;
import com.hrmc.entity.Employee;
import com.hrmc.entity.EmployeeHistory;
import com.hrmc.enums.EmploymentStatus;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.DepartmentRepository;
import com.hrmc.repository.EmployeeHistoryRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.service.EmployeeService;

import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeHistoryRepository employeeHistoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateRequest request) {

        logger.info("Creating employee with email: {}", request.getEmail());

        if (employeeRepository.existsByEmail(request.getEmail())) {
            logger.warn("Duplicate employee email attempt: {}", request.getEmail());
            throw new DuplicateResourceException("Employee email already exists");
        }

        if (employeeRepository.existsByPhone(request.getPhone())) {
            logger.warn("Duplicate employee phone attempt: {}", request.getPhone());
            throw new DuplicateResourceException("Employee phone already exists");
        }

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> {
                    logger.error("Department not found with id: {}", request.getDepartmentId());
                    return new ResourceNotFoundException("Department not found");
                });

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .designation(request.getDesignation())
                .salary(request.getSalary())
                .employmentStatus(EmploymentStatus.ACTIVE)
                .department(department)
                .build();

        Employee savedEmployee = employeeRepository.save(employee);

        EmployeeHistory history = EmployeeHistory.builder()
                .employee(savedEmployee)
                .action("Employee created")
                .performedBy("SYSTEM")
                .build();

        employeeHistoryRepository.save(history);

        logger.info("Employee created successfully with id: {}", savedEmployee.getId());

        EmployeeResponse response =
                modelMapper.map(savedEmployee, EmployeeResponse.class);

        response.setDepartmentName(
                savedEmployee.getDepartment().getDepartmentName()
        );

        return response;
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {

        logger.info("Fetching employee with id: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Employee not found with id: {}", id);
                    return new ResourceNotFoundException("Employee not found");
                });

        EmployeeResponse response =
                modelMapper.map(employee, EmployeeResponse.class);

        response.setDepartmentName(
                employee.getDepartment().getDepartmentName()
        );

        return response;
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {

        logger.info("Fetching all employees");

        return employeeRepository.findAll()
                .stream()
                .map(employee -> {
                    EmployeeResponse response =
                            modelMapper.map(employee, EmployeeResponse.class);

                    response.setDepartmentName(
                            employee.getDepartment().getDepartmentName()
                    );

                    return response;
                })
                .toList();
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request) {

        logger.info("Updating employee with id: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Employee not found for update with id: {}", id);
                    return new ResourceNotFoundException("Employee not found");
                });

        if (request.getFirstName() != null) {
            employee.setFirstName(request.getFirstName());
        }

        if (request.getLastName() != null) {
            employee.setLastName(request.getLastName());
        }

        if (request.getPhone() != null) {
            employee.setPhone(request.getPhone());
        }

        if (request.getDesignation() != null) {
            employee.setDesignation(request.getDesignation());
        }

        if (request.getSalary() != null) {
            employee.setSalary(request.getSalary());
        }

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> {
                        logger.error("Department not found with id: {}", request.getDepartmentId());
                        return new ResourceNotFoundException("Department not found");
                    });

            employee.setDepartment(department);
        }

        Employee updatedEmployee = employeeRepository.save(employee);

        EmployeeHistory history = EmployeeHistory.builder()
                .employee(updatedEmployee)
                .action("Employee updated")
                .performedBy("SYSTEM")
                .build();

        employeeHistoryRepository.save(history);

        logger.info("Employee updated successfully with id: {}", updatedEmployee.getId());

        EmployeeResponse response =
                modelMapper.map(updatedEmployee, EmployeeResponse.class);

        response.setDepartmentName(
                updatedEmployee.getDepartment().getDepartmentName()
        );

        return response;
    }

    @Override
    public void deleteEmployee(Long id) {

        logger.warn("Deleting employee with id: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Employee not found for delete with id: {}", id);
                    return new ResourceNotFoundException("Employee not found");
                });

        EmployeeHistory history = EmployeeHistory.builder()
                .employee(employee)
                .action("Employee deleted")
                .performedBy("SYSTEM")
                .build();

        employeeHistoryRepository.save(history);

        employeeRepository.delete(employee);

        logger.info("Employee deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeHistoryResponse> getEmployeeHistory(Long employeeId) {

        logger.info("Fetching employee history for employee id: {}", employeeId);

        employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    logger.error("Employee not found for history lookup: {}", employeeId);
                    return new ResourceNotFoundException("Employee not found");
                });

        return employeeHistoryRepository.findByEmployeeId(employeeId)
                .stream()
                .map(history ->
                        EmployeeHistoryResponse.builder()
                                .id(history.getId())
                                .action(history.getAction())
                                .performedBy(history.getPerformedBy())
                                .createdAt(history.getCreatedAt())
                                .build()
                )
                .toList();
    }
}
package com.hrmc.service;

import com.hrmc.dto.request.EmployeeCreateRequest;
import com.hrmc.dto.request.EmployeeUpdateRequest;
import com.hrmc.dto.response.EmployeeHistoryResponse;
import com.hrmc.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeCreateRequest request);

    EmployeeResponse getEmployeeById(Long id);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);

    void deleteEmployee(Long id);

    List<EmployeeHistoryResponse> getEmployeeHistory(Long employeeId);
}
package com.hrmc.service;

import java.util.List;
import java.util.Map;

import com.hrmc.dto.response.EmployeeResponse;

public interface AdminService {

    Map<String, Object> getDashboardStats();

    List<EmployeeResponse> getAllEmployees();

    void forceDeleteEmployee(Long id);
}
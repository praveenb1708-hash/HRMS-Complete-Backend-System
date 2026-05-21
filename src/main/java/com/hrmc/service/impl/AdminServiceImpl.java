package com.hrmc.service.impl;

import com.hrmc.dto.response.EmployeeResponse;
import com.hrmc.entity.Employee;
import com.hrmc.repository.AttendanceRepository;
import com.hrmc.repository.DepartmentRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.repository.LeaveRepository;
import com.hrmc.repository.PayrollRepository;
import com.hrmc.service.AdminService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRepository leaveRepository;
    private final PayrollRepository payrollRepository;
    private final ModelMapper modelMapper;

    @Override
    public Map<String, Object> getDashboardStats() {

        Map<String, Object> stats = new HashMap<>();

        stats.put("totalEmployees", employeeRepository.count());
        stats.put("totalDepartments", departmentRepository.count());
        stats.put("totalAttendance", attendanceRepository.count());
        stats.put("totalLeaves", leaveRepository.count());
        stats.put("totalPayrolls", payrollRepository.count());

        return stats;
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {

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
    public void forceDeleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );

        employeeRepository.delete(employee);
    }
}
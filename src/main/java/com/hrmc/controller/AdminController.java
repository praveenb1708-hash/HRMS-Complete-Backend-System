package com.hrmc.controller;

import com.hrmc.dto.response.ApiResponse;
import com.hrmc.dto.response.EmployeeResponse;
import com.hrmc.service.AdminService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {

        Map<String, Object> stats =
                adminService.getDashboardStats();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Dashboard stats fetched", stats)
        );
    }

    @GetMapping("/employees")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployeesAdmin() {

        List<EmployeeResponse> employees =
                adminService.getAllEmployees();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "All employees fetched", employees)
        );
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<ApiResponse<String>> forceDeleteEmployee(
            @PathVariable Long id) {

        adminService.forceDeleteEmployee(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employee deleted by admin", null)
        );
    }
}
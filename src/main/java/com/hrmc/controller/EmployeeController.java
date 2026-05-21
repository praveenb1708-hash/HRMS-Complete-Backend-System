package com.hrmc.controller;

import com.hrmc.dto.request.EmployeeCreateRequest;
import com.hrmc.dto.request.EmployeeUpdateRequest;
import com.hrmc.dto.response.ApiResponse;
import com.hrmc.dto.response.EmployeeHistoryResponse;
import com.hrmc.dto.response.EmployeeResponse;
import com.hrmc.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody EmployeeCreateRequest request) {

        EmployeeResponse response = employeeService.createEmployee(request);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Employee created successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployees() {

        List<EmployeeResponse> employees = employeeService.getAllEmployees();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employees fetched successfully", employees)
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponse employee = employeeService.getEmployeeById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employee fetched successfully", employee)
        );
    }
    @GetMapping("/{id}/history")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<ApiResponse<List<EmployeeHistoryResponse>>> getEmployeeHistory(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Employee history fetched successfully",
                        employeeService.getEmployeeHistory(id)
                )
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeUpdateRequest request) {

        EmployeeResponse updatedEmployee = employeeService.updateEmployee(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employee updated successfully", updatedEmployee)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employee deleted successfully", null)
        );
    }
}
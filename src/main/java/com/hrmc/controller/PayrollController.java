package com.hrmc.controller;

import com.hrmc.dto.request.PayrollRequest;
import com.hrmc.dto.response.ApiResponse;
import com.hrmc.dto.response.PayrollResponse;
import com.hrmc.service.PayrollService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping("/generate")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<ApiResponse<PayrollResponse>> generatePayroll(
            @Valid @RequestBody PayrollRequest request) {

        PayrollResponse response =
                payrollService.generatePayroll(request);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Payroll generated successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
    public ResponseEntity<ApiResponse<List<PayrollResponse>>> getEmployeePayroll(
            @PathVariable Long employeeId) {

        List<PayrollResponse> payrolls =
                payrollService.getPayrollByEmployee(employeeId);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Payroll records fetched", payrolls)
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<ApiResponse<List<PayrollResponse>>> getAllPayrolls() {

        List<PayrollResponse> payrolls =
                payrollService.getAllPayrolls();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "All payroll records fetched", payrolls)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deletePayroll(
            @PathVariable Long id) {

        payrollService.deletePayroll(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Payroll deleted successfully", null)
        );
    }
}
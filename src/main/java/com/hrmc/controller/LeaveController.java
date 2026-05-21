package com.hrmc.controller;

import com.hrmc.dto.request.LeaveApprovalRequest;
import com.hrmc.dto.request.LeaveRequestDto;
import com.hrmc.dto.response.ApiResponse;
import com.hrmc.dto.response.LeaveResponse;
import com.hrmc.service.LeaveService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping
    @PreAuthorize("hasAnyRole('EMPLOYEE','HR','ADMIN')")
    public ResponseEntity<ApiResponse<LeaveResponse>> applyLeave(
            @Valid @RequestBody LeaveRequestDto request) {

        LeaveResponse response = leaveService.applyLeave(request);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Leave applied successfully", response),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<ApiResponse<LeaveResponse>> approveLeave(
            @PathVariable Long id,
            @Valid @RequestBody LeaveApprovalRequest request) {

        LeaveResponse response = leaveService.approveLeave(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Leave approved successfully", response)
        );
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<ApiResponse<LeaveResponse>> rejectLeave(
            @PathVariable Long id,
            @Valid @RequestBody LeaveApprovalRequest request) {

        LeaveResponse response = leaveService.rejectLeave(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Leave rejected successfully", response)
        );
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('EMPLOYEE','HR','ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<List<LeaveResponse>>> getEmployeeLeaves(
            @PathVariable Long employeeId) {

        List<LeaveResponse> leaves =
                leaveService.getLeavesByEmployee(employeeId);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Employee leave history fetched", leaves)
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<ApiResponse<List<LeaveResponse>>> getAllLeaves() {

        List<LeaveResponse> leaves =
                leaveService.getAllLeaves();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "All leave requests fetched", leaves)
        );
    }
}
package com.hrmc.controller;

import com.hrmc.dto.request.AttendanceRequest;
import com.hrmc.dto.response.ApiResponse;
import com.hrmc.dto.response.AttendanceResponse;
import com.hrmc.service.AttendanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<ApiResponse<AttendanceResponse>> markAttendance(
            @Valid @RequestBody AttendanceRequest request) {

        AttendanceResponse response = attendanceService.markAttendance(request);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Attendance marked successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getEmployeeAttendance(
            @PathVariable Long employeeId) {

        List<AttendanceResponse> attendance =
                attendanceService.getAttendanceByEmployee(employeeId);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Attendance fetched successfully", attendance)
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getAllAttendance() {

        List<AttendanceResponse> attendance =
                attendanceService.getAllAttendance();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "All attendance fetched successfully", attendance)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteAttendance(
            @PathVariable Long id) {

        attendanceService.deleteAttendance(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Attendance deleted successfully", null)
        );
    }
}
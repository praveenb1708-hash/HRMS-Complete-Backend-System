package com.hrmc.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AttendanceRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    private LocalDate attendanceDate;

    @NotBlank
    private String status;
}
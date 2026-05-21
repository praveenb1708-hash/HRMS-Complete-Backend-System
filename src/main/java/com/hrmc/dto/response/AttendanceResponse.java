package com.hrmc.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AttendanceResponse {

    private Long id;
    private String employeeName;
    private LocalDate attendanceDate;
    private String status;
}
package com.hrmc.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveResponse {

    private Long id;
    private String employeeName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String status;
}
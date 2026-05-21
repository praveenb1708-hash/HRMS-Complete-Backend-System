package com.hrmc.dto.response;

import lombok.Data;

@Data
public class PayrollResponse {

    private Long id;
    private String employeeName;
    private Integer month;
    private Integer year;
    private Double baseSalary;
    private Double calculatedSalary;
}
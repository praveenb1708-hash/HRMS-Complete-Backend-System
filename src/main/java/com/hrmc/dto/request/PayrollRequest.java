package com.hrmc.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PayrollRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    private Integer month;

    @NotNull
    private Integer year;
}
package com.hrmc.dto.request;

import lombok.Data;

@Data
public class EmployeeUpdateRequest {

    private String firstName;
    private String lastName;
    private String phone;
    private Long departmentId;
    private String designation;
    private Double salary;
}
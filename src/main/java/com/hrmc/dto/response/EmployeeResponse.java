package com.hrmc.dto.response;

import lombok.Data;

@Data
public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String departmentName;
    private String designation;
    private Double salary;
}
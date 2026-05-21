package com.hrmc.service;

import com.hrmc.dto.request.PayrollRequest;
import com.hrmc.dto.response.PayrollResponse;

import java.util.List;

public interface PayrollService {

    PayrollResponse generatePayroll(PayrollRequest request);

    List<PayrollResponse> getPayrollByEmployee(Long employeeId);

    List<PayrollResponse> getAllPayrolls();

    void deletePayroll(Long id);
}
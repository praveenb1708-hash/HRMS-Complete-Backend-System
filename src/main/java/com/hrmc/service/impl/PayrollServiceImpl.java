package com.hrmc.service.impl;

import com.hrmc.dto.request.PayrollRequest;
import com.hrmc.dto.response.PayrollResponse;
import com.hrmc.entity.Attendance;
import com.hrmc.entity.Employee;
import com.hrmc.entity.Payroll;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.AttendanceRepository;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.repository.PayrollRepository;
import com.hrmc.service.PayrollService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private static final Logger logger =
            LoggerFactory.getLogger(PayrollServiceImpl.class);

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;

    @Override
    public PayrollResponse generatePayroll(PayrollRequest request) {

        logger.info("Generating payroll for employee id: {}", request.getEmployeeId());

        if (payrollRepository.findByEmployeeIdAndMonthAndYear(
                request.getEmployeeId(),
                request.getMonth(),
                request.getYear()
        ).isPresent()) {
            logger.warn("Duplicate payroll generation attempt for employee id: {}", request.getEmployeeId());
            throw new DuplicateResourceException("Payroll already generated");
        }

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> {
                    logger.error("Employee not found with id: {}", request.getEmployeeId());
                    return new ResourceNotFoundException("Employee not found");
                });

        LocalDate startDate =
                LocalDate.of(request.getYear(), request.getMonth(), 1);

        LocalDate endDate =
                startDate.withDayOfMonth(startDate.lengthOfMonth());

        List<Attendance> attendanceList =
                attendanceRepository.findByEmployeeIdAndAttendanceDateBetween(
                        request.getEmployeeId(),
                        startDate,
                        endDate
                );

        long presentDays = attendanceList.stream()
                .filter(a -> a.getStatus().name().equals("PRESENT"))
                .count();

        double calculatedSalary =
                (employee.getSalary() / 30) * presentDays;

        Payroll payroll = Payroll.builder()
                .employee(employee)
                .month(request.getMonth())
                .year(request.getYear())
                .baseSalary(employee.getSalary())
                .calculatedSalary(calculatedSalary)
                .build();

        Payroll savedPayroll = payrollRepository.save(payroll);

        logger.info("Payroll generated successfully with id: {}", savedPayroll.getId());

        return mapToResponse(savedPayroll);
    }

    @Override
    public List<PayrollResponse> getPayrollByEmployee(Long employeeId) {

        logger.info("Fetching payroll history for employee id: {}", employeeId);

        return payrollRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<PayrollResponse> getAllPayrolls() {

        logger.info("Fetching all payroll records");

        return payrollRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void deletePayroll(Long id) {

        logger.warn("Deleting payroll with id: {}", id);

        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Payroll not found with id: {}", id);
                    return new ResourceNotFoundException("Payroll not found");
                });

        payrollRepository.delete(payroll);

        logger.info("Payroll deleted successfully with id: {}", id);
    }

    private PayrollResponse mapToResponse(Payroll payroll) {
        PayrollResponse response = new PayrollResponse();

        response.setId(payroll.getId());
        response.setMonth(payroll.getMonth());
        response.setYear(payroll.getYear());
        response.setBaseSalary(payroll.getBaseSalary());
        response.setCalculatedSalary(payroll.getCalculatedSalary());
        response.setEmployeeName(
                payroll.getEmployee().getFirstName() + " " +
                payroll.getEmployee().getLastName()
        );

        return response;
    }
}
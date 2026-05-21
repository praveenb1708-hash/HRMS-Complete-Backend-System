package com.hrmc.service.impl;

import com.hrmc.dto.request.LeaveApprovalRequest;
import com.hrmc.dto.request.LeaveRequestDto;
import com.hrmc.dto.response.LeaveResponse;
import com.hrmc.entity.Employee;
import com.hrmc.entity.LeaveRequest;
import com.hrmc.enums.LeaveStatus;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.EmployeeRepository;
import com.hrmc.repository.LeaveRepository;
import com.hrmc.service.LeaveService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private static final Logger logger =
            LoggerFactory.getLogger(LeaveServiceImpl.class);

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public LeaveResponse applyLeave(LeaveRequestDto request) {

        logger.info("Applying leave for employee id: {}", request.getEmployeeId());

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> {
                    logger.error("Employee not found with id: {}", request.getEmployeeId());
                    return new ResourceNotFoundException("Employee not found");
                });

        LeaveRequest leave = LeaveRequest.builder()
                .employee(employee)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .status(LeaveStatus.PENDING)
                .build();

        LeaveRequest savedLeave = leaveRepository.save(leave);

        logger.info("Leave request created successfully with id: {}", savedLeave.getId());

        return mapToResponse(savedLeave);
    }

    @Override
    public LeaveResponse approveLeave(Long id, LeaveApprovalRequest request) {

        logger.info("Approving leave request id: {}", id);

        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Leave request not found with id: {}", id);
                    return new ResourceNotFoundException("Leave request not found");
                });

        leave.setStatus(LeaveStatus.APPROVED);

        LeaveRequest updatedLeave = leaveRepository.save(leave);

        logger.info("Leave approved successfully for request id: {}", id);

        return mapToResponse(updatedLeave);
    }

    @Override
    public LeaveResponse rejectLeave(Long id, LeaveApprovalRequest request) {

        logger.warn("Rejecting leave request id: {}", id);

        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Leave request not found with id: {}", id);
                    return new ResourceNotFoundException("Leave request not found");
                });

        leave.setStatus(LeaveStatus.REJECTED);

        LeaveRequest updatedLeave = leaveRepository.save(leave);

        logger.info("Leave rejected successfully for request id: {}", id);

        return mapToResponse(updatedLeave);
    }

    @Override
    public List<LeaveResponse> getLeavesByEmployee(Long employeeId) {

        logger.info("Fetching leave history for employee id: {}", employeeId);

        return leaveRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<LeaveResponse> getAllLeaves() {

        logger.info("Fetching all leave requests");

        return leaveRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private LeaveResponse mapToResponse(LeaveRequest leave) {
        LeaveResponse response = new LeaveResponse();

        response.setId(leave.getId());
        response.setStartDate(leave.getStartDate());
        response.setEndDate(leave.getEndDate());
        response.setReason(leave.getReason());
        response.setStatus(leave.getStatus().name());
        response.setEmployeeName(
                leave.getEmployee().getFirstName() + " " +
                leave.getEmployee().getLastName()
        );

        return response;
    }
}
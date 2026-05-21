package com.hrmc.service;

import com.hrmc.dto.request.LeaveApprovalRequest;
import com.hrmc.dto.request.LeaveRequestDto;
import com.hrmc.dto.response.LeaveResponse;

import java.util.List;

public interface LeaveService {

    LeaveResponse applyLeave(LeaveRequestDto request);

    LeaveResponse approveLeave(Long id, LeaveApprovalRequest request);

    LeaveResponse rejectLeave(Long id, LeaveApprovalRequest request);

    List<LeaveResponse> getLeavesByEmployee(Long employeeId);

    List<LeaveResponse> getAllLeaves();
}
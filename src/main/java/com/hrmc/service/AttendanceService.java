package com.hrmc.service;

import com.hrmc.dto.request.AttendanceRequest;
import com.hrmc.dto.response.AttendanceResponse;

import java.util.List;

public interface AttendanceService {

    AttendanceResponse markAttendance(AttendanceRequest request);

    List<AttendanceResponse> getAttendanceByEmployee(Long employeeId);

    List<AttendanceResponse> getAllAttendance();

    void deleteAttendance(Long id);
}
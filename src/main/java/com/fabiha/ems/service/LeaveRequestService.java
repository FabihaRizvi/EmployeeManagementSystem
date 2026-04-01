package com.fabiha.ems.service;

import com.fabiha.ems.dto.LeaveRequestDTO;

import java.util.List;
import java.util.Map;

public interface LeaveRequestService extends BaseService<LeaveRequestDTO, Long> {
    LeaveRequestDTO approveRequest(Long id, Long managerId, String status);

    Map<String, Integer> getLeaveBalance(Long employeeId);

    List<LeaveRequestDTO> getDepartmentLeaveCalendar(Long departmentId);
}

package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.LeaveRequestDTO;
import com.fabiha.ems.model.LeaveRequest;

public class LeaveRequestMapper {

    private LeaveRequestMapper() {}

    public static LeaveRequestDTO toDTO(LeaveRequest r) {
        if (r == null) {
            return null;
        }
        LeaveRequestDTO dto = new LeaveRequestDTO();
        dto.setId(r.getId());
        dto.setEmployeeId(r.getEmployee() != null ? r.getEmployee().getId() : null);
        dto.setLeaveTypeId(r.getLeaveType() != null ? r.getLeaveType().getId() : null);
        dto.setStartDate(r.getStartDate());
        dto.setEndDate(r.getEndDate());
        dto.setReason(r.getReason());
        dto.setStatus(r.getStatus() != null ? r.getStatus().name() : null);
        if (r.getApprovedBy() != null) {
            dto.setApprovedById(r.getApprovedBy().getId());
        }
        dto.setAppliedDate(r.getAppliedDate());
        return dto;
    }
}

package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.AttendanceDTO;
import com.fabiha.ems.model.Attendance;

public class AttendanceMapper {

    private AttendanceMapper() {}

    public static AttendanceDTO toDTO(Attendance a) {
        if (a == null) {
            return null;
        }
        AttendanceDTO dto = new AttendanceDTO();
        dto.setId(a.getId());
        dto.setEmployeeId(a.getEmployee() != null ? a.getEmployee().getId() : null);
        dto.setAttendanceDate(a.getAttendanceDate());
        dto.setCheckIn(a.getCheckIn());
        dto.setCheckOut(a.getCheckOut());
        dto.setStatus(a.getStatus());
        dto.setRemarks(a.getRemarks());
        return dto;
    }
}

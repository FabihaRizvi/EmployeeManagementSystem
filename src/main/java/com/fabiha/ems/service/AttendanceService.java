package com.fabiha.ems.service;

import com.fabiha.ems.dto.AttendanceDTO;
import java.util.List;

public interface AttendanceService extends BaseService<AttendanceDTO, Long> {
    AttendanceDTO checkIn(Long employeeId);
    AttendanceDTO checkOut(Long employeeId);
    List<AttendanceDTO> getAttendanceHistory(Long employeeId);
}

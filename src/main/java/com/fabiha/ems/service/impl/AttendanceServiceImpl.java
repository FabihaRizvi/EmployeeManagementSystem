package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.AttendanceDTO;
import com.fabiha.ems.mapper.AttendanceMapper;
import com.fabiha.ems.model.Attendance;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.AttendanceRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.service.AttendanceService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceServiceImpl extends AbstractBaseServiceImpl<Attendance, AttendanceDTO, Long> implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    protected JpaRepository<Attendance, Long> getRepository() {
        return attendanceRepository;
    }

    @Override
    protected AttendanceDTO toDTO(Attendance entity) {
        return AttendanceMapper.toDTO(entity);
    }

    @Override
    protected Attendance createEntity(AttendanceDTO dto) {
        throw new UnsupportedOperationException("Use check in / check out methods to manage attendance");
    }

    @Override
    public AttendanceDTO create(AttendanceDTO dto) {
        throw new UnsupportedOperationException("Use check in / check out methods to manage attendance");
    }

    @Override
    protected void updateEntity(Attendance a, AttendanceDTO dto) {
        a.setStatus(dto.getStatus());
        a.setRemarks(dto.getRemarks());
    }

    @Override
    public AttendanceDTO checkIn(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        Attendance attendance = attendanceRepository.findByEmployeeIdAndAttendanceDate(employeeId, today)
                .orElse(new Attendance());

        if (attendance.getId() == null) {
            attendance.setEmployee(employee);
            attendance.setAttendanceDate(today);
            attendance.setCheckIn(now);

            if (now.isAfter(LocalTime.of(9, 0))) {
                attendance.setStatus("LATE");
                attendance.setRemarks("Arrived late");
            } else {
                attendance.setStatus("PRESENT");
                attendance.setRemarks("On time");
            }
        } else {
            throw new IllegalArgumentException("Already checked in today.");
        }

        return AttendanceMapper.toDTO(attendanceRepository.save(attendance));
    }

    @Override
    public AttendanceDTO checkOut(Long employeeId) {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        Attendance attendance = attendanceRepository.findByEmployeeIdAndAttendanceDate(employeeId, today)
                .orElseThrow(() -> new ResourceNotFoundException("No check-in record found for today."));

        if (attendance.getCheckOut() != null) {
            throw new IllegalArgumentException("Already checked out today.");
        }

        attendance.setCheckOut(now);

        if (now.isBefore(LocalTime.of(18, 0))) {
            String existingRemarks = attendance.getRemarks() != null ? attendance.getRemarks() : "";
            attendance.setRemarks(existingRemarks + " | Early departure");
            if (!"LATE".equals(attendance.getStatus())) {
                attendance.setStatus("EARLY_DEPARTURE");
            }
        }

        return AttendanceMapper.toDTO(attendanceRepository.save(attendance));
    }

    @Override
    public List<AttendanceDTO> getAttendanceHistory(Long employeeId) {
        return attendanceRepository.findByEmployeeIdOrderByAttendanceDateDesc(employeeId)
                .stream().map(AttendanceMapper::toDTO).toList();
    }
}

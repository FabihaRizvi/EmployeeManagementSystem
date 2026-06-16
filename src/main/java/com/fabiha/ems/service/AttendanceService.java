package com.fabiha.ems.service;

import com.fabiha.ems.dto.AttendanceDTO;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.mapper.AttendanceMapper;
import com.fabiha.ems.model.Attendance;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.repository.AttendanceRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.repository.UserRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceService extends AbstractBaseService<Attendance, AttendanceDTO, Long> {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             EmployeeRepository employeeRepository,
                             UserRepository userRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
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
        throw new UnsupportedOperationException("Use checkIn / checkOut methods to manage attendance");
    }

    @Override
    public AttendanceDTO create(AttendanceDTO dto) {
        throw new UnsupportedOperationException("Use checkIn / checkOut methods to manage attendance");
    }

    @Override
    protected void updateEntity(Attendance a, AttendanceDTO dto) {
        a.setStatus(dto.getStatus());
        a.setRemarks(dto.getRemarks());
    }

    private void verifyOwnership(Long employeeId) {
        String loggedInEmail = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        String role = userRepository.findByEmail(loggedInEmail)
                .map(u -> u.getRole())
                .orElse("EMPLOYEE");

        if ("ADMIN".equals(role) || "MANAGER".equals(role)) {
            return;
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (!employee.getEmail().equals(loggedInEmail)) {
            throw new AccessDeniedException("You can only manage your own attendance.");
        }
    }

    public AttendanceDTO checkIn(Long employeeId) {
        verifyOwnership(employeeId);

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        Attendance attendance = attendanceRepository
                .findByEmployeeIdAndAttendanceDate(employeeId, today)
                .orElse(new Attendance());

        if (attendance.getId() != null) {
            throw new IllegalArgumentException("Already checked in today.");
        }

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

        return AttendanceMapper.toDTO(attendanceRepository.save(attendance));
    }

    public AttendanceDTO checkOut(Long employeeId) {
        verifyOwnership(employeeId);

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        Attendance attendance = attendanceRepository
                .findByEmployeeIdAndAttendanceDate(employeeId, today)
                .orElseThrow(() -> new ResourceNotFoundException("No check in record found for today."));

        if (attendance.getCheckOut() != null) {
            throw new IllegalArgumentException("Already checked out today.");
        }

        attendance.setCheckOut(now);

        if (now.isBefore(LocalTime.of(18, 0))) {
            String existing = attendance.getRemarks() != null ? attendance.getRemarks() : "";
            attendance.setRemarks(existing + " | Early departure");
            if (!"LATE".equals(attendance.getStatus())) {
                attendance.setStatus("EARLY DEPARTURE");
            }
        }

        return AttendanceMapper.toDTO(attendanceRepository.save(attendance));
    }

    public List<AttendanceDTO> getAttendanceHistory(Long employeeId) {
        return attendanceRepository
                .findByEmployeeIdOrderByAttendanceDateDesc(employeeId)
                .stream()
                .map(AttendanceMapper::toDTO)
                .toList();
    }
}
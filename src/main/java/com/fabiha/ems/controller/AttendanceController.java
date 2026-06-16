package com.fabiha.ems.controller;

import com.fabiha.ems.dto.AttendanceDTO;
import com.fabiha.ems.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_OWN_ATTENDANCE', 'CAN_VIEW_ATTENDANCE')")
    @PostMapping("/check-in")
    public ResponseEntity<AttendanceDTO> checkIn(@RequestParam Long employeeId) {
        return ResponseEntity.ok(attendanceService.checkIn(employeeId));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_OWN_ATTENDANCE', 'CAN_VIEW_ATTENDANCE')")
    @PutMapping("/check-out")
    public ResponseEntity<AttendanceDTO> checkOut(@RequestParam Long employeeId) {
        return ResponseEntity.ok(attendanceService.checkOut(employeeId));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_ATTENDANCE', 'CAN_VIEW_OWN_ATTENDANCE')")
    @GetMapping("/{employeeId}")
    public ResponseEntity<List<AttendanceDTO>> getAttendanceHistory(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.getAttendanceHistory(employeeId));
    }

    @PreAuthorize("hasAuthority('CAN_VIEW_ATTENDANCE')")
    @GetMapping
    public ResponseEntity<List<AttendanceDTO>> getAllAttendances() {
        return ResponseEntity.ok(attendanceService.getAll());
    }
}

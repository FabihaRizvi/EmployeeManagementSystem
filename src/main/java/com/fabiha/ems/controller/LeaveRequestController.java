package com.fabiha.ems.controller;

import com.fabiha.ems.dto.LeaveRequestDTO;
import com.fabiha.ems.service.LeaveRequestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
        this.service = service;
    }

    @PreAuthorize("hasAuthority('CAN_REQUEST_LEAVE')")
    @PostMapping
    public ResponseEntity<LeaveRequestDTO> createRequest(@Valid @RequestBody LeaveRequestDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_REQUEST_LEAVE')")
    @GetMapping
    public ResponseEntity<List<LeaveRequestDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PreAuthorize("hasAuthority('CAN_APPROVE_LEAVE')")
    @PatchMapping("/{id}/approve")
    public ResponseEntity<LeaveRequestDTO> approveRequest(
            @PathVariable Long id,
            @RequestParam Long managerId,
            @RequestParam String status) {
        return ResponseEntity.ok(service.approveRequest(id, managerId, status));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_REQUEST_LEAVE')")
    @GetMapping("/balance/{employeeId}")
    public ResponseEntity<Map<String, Integer>> getLeaveBalance(@PathVariable Long employeeId) {
        return ResponseEntity.ok(service.getLeaveBalance(employeeId));
    }

    @PreAuthorize("hasAuthority('CAN_VIEW_EMPLOYEE')")
    @GetMapping("/calendar")
    public ResponseEntity<List<LeaveRequestDTO>> getDepartmentLeaveCalendar(@RequestParam Long departmentId) {
        return ResponseEntity.ok(service.getDepartmentLeaveCalendar(departmentId));
    }

    @PreAuthorize("hasAuthority('CAN_MANAGE_LEAVE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaveRequest(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

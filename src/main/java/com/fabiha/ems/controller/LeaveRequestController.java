package com.fabiha.ems.controller;

import com.fabiha.ems.dto.LeaveRequestDTO;
import com.fabiha.ems.service.LeaveRequestService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LeaveRequestDTO> createRequest(@Valid @RequestBody LeaveRequestDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public List<LeaveRequestDTO> getAll() {
        return service.getAll();
    }

    @PatchMapping("/{id}/approve")
    public ResponseEntity<LeaveRequestDTO> approveRequest(@PathVariable Long id, @RequestParam Long managerId,
            @RequestParam String status) {
        return ResponseEntity.ok(service.approveRequest(id, managerId, status));
    }

    @GetMapping("/balance/{employeeId}")
    public java.util.Map<String, Integer> getLeaveBalance(@PathVariable Long employeeId) {
        return service.getLeaveBalance(employeeId);
    }

    @GetMapping("/calendar")
    public List<LeaveRequestDTO> getDepartmentLeaveCalendar(@RequestParam Long departmentId) {
        return service.getDepartmentLeaveCalendar(departmentId);
    }
}

package com.fabiha.ems.controller;

import com.fabiha.ems.dto.LeaveTypeDTO;
import com.fabiha.ems.service.LeaveTypeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

    private final LeaveTypeService service;

    public LeaveTypeController(LeaveTypeService service) {
        this.service = service;
    }

    @PreAuthorize("hasAuthority('CAN_MANAGE_LEAVE')")
    @PostMapping
    public ResponseEntity<LeaveTypeDTO> createLeaveType(@Valid @RequestBody LeaveTypeDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_REQUEST_LEAVE')")
    @GetMapping
    public ResponseEntity<List<LeaveTypeDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}

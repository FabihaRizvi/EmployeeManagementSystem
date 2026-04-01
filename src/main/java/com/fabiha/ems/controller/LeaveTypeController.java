package com.fabiha.ems.controller;

import com.fabiha.ems.dto.LeaveTypeDTO;
import com.fabiha.ems.service.LeaveTypeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

    private final LeaveTypeService service;

    public LeaveTypeController(LeaveTypeService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LeaveTypeDTO> createLeaveType(@Valid @RequestBody LeaveTypeDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public List<LeaveTypeDTO> getAll(){
        return service.getAll();
    }
}

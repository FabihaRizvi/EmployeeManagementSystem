package com.fabiha.ems.controller;

import com.fabiha.ems.dto.AssetAssignmentDTO;
import com.fabiha.ems.service.AssetAssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/asset-assignments")
@PreAuthorize("hasAuthority('CAN_ASSIGN_ASSETS')")
public class AssetAssignmentController {

    private final AssetAssignmentService service;

    public AssetAssignmentController(AssetAssignmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AssetAssignmentDTO> createAssignment(@Valid @RequestBody AssetAssignmentDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetAssignmentDTO> getAssignment(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<AssetAssignmentDTO>> getAllAssignments() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AssetAssignmentDTO>> getAssignmentsByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(service.getAssignmentsByEmployee(employeeId));
    }

    @GetMapping("/asset/{assetId}")
    public ResponseEntity<List<AssetAssignmentDTO>> getAssignmentsByAsset(@PathVariable Long assetId) {
        return ResponseEntity.ok(service.getAssignmentsByAsset(assetId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssetAssignmentDTO> updateAssignment(@PathVariable Long id, @Valid @RequestBody AssetAssignmentDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

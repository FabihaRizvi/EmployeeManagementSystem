package com.fabiha.ems.controller;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PreAuthorize("hasAuthority('CAN_CREATE_EMPLOYEE')")
    @PostMapping
    public ResponseEntity<RoleDTO> createRole(@Valid @RequestBody RoleDTO dto) {
        return ResponseEntity.ok(roleService.create(dto));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_VIEW_PROFILE')")
    @GetMapping("/{id}")
    public ResponseEntity<RoleDTO> getRole(@PathVariable Long id) {
        return ResponseEntity.ok(roleService.getById(id));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_VIEW_PROFILE')")
    @GetMapping
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAll());
    }

    @PreAuthorize("hasAuthority('CAN_UPDATE_EMPLOYEE')")
    @PutMapping("/{id}")
    public ResponseEntity<RoleDTO> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody RoleDTO dto) {
        return ResponseEntity.ok(roleService.update(id, dto));
    }

    @PreAuthorize("hasAuthority('CAN_DELETE_EMPLOYEE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

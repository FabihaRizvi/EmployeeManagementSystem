package com.fabiha.ems.controller;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.service.RoleService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<RoleDTO> createRole(
            @Valid @RequestBody RoleDTO dto){

        return ResponseEntity.ok(
                roleService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleDTO> getRole(@PathVariable Long id){

        return ResponseEntity.ok(
                roleService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<RoleDTO>> getAllRoles(){

        return ResponseEntity.ok(
                roleService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleDTO> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody RoleDTO dto){

        return ResponseEntity.ok(
                roleService.update(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id){

        roleService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
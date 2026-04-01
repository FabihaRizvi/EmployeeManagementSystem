package com.fabiha.ems.controller;

import com.fabiha.ems.dto.DepartmentDTO;
import com.fabiha.ems.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> createDepartment(
            @Valid @RequestBody DepartmentDTO dto){

        return ResponseEntity.ok(
                departmentService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDTO> getDepartment(@PathVariable Long id){

        return ResponseEntity.ok(
                departmentService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments(){

        return ResponseEntity.ok(
                departmentService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentDTO dto){

        return ResponseEntity.ok(
                departmentService.update(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id){

        departmentService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
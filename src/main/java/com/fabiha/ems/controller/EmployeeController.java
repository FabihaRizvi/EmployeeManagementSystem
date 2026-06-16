package com.fabiha.ems.controller;

import com.fabiha.ems.dto.EmployeeDTO;
import com.fabiha.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @PreAuthorize("hasAuthority('CAN_CREATE_EMPLOYEE')")
    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(
            @Valid @RequestBody EmployeeDTO dto){

        return ResponseEntity.ok(
                employeeService.create(dto));
    }

    @PreAuthorize("hasAnyAuthority('CAN_VIEW_EMPLOYEE', 'CAN_VIEW_PROFILE')")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Long id){

        return ResponseEntity.ok(
                employeeService.getById(id));
    }

    @PreAuthorize("hasAuthority('CAN_VIEW_EMPLOYEE')")
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){

        return ResponseEntity.ok(
                employeeService.getAll());
    }

    @PreAuthorize("hasAuthority('CAN_UPDATE_EMPLOYEE')")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto){

        return ResponseEntity.ok(
                employeeService.update(id,dto));
    }

    @PreAuthorize("hasAuthority('CAN_DELETE_EMPLOYEE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
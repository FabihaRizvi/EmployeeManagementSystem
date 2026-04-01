package com.fabiha.ems.controller;

import com.fabiha.ems.dto.EmployeeDocumentDTO;
import com.fabiha.ems.service.EmployeeDocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/employee-documents")
public class EmployeeDocumentController {

    private final EmployeeDocumentService service;

    public EmployeeDocumentController(EmployeeDocumentService service) {
        this.service = service;
    }

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<EmployeeDocumentDTO> uploadDocument(
            @RequestParam("employeeId") Long employeeId,
            @RequestParam("documentType") String documentType,
            @RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        return ResponseEntity.ok(service.uploadFile(employeeId, documentType, file));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDocumentDTO> getDocument(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDocumentDTO>> getAllDocuments() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<EmployeeDocumentDTO>> getEmployeeDocuments(@PathVariable Long employeeId) {
        return ResponseEntity.ok(service.getDocumentsByEmployeeId(employeeId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDocumentDTO> updateDocument(@PathVariable Long id, @Valid @RequestBody EmployeeDocumentDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

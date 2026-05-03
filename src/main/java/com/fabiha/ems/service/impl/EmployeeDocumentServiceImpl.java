package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.EmployeeDocumentDTO;
import com.fabiha.ems.mapper.EmployeeDocumentMapper;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.model.EmployeeDocument;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.EmployeeDocumentRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.service.EmployeeDocumentService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeDocumentServiceImpl extends AbstractBaseServiceImpl<EmployeeDocument, EmployeeDocumentDTO, Long> implements EmployeeDocumentService {

    private final EmployeeDocumentRepository documentRepository;
    private final EmployeeRepository employeeRepository;

    public EmployeeDocumentServiceImpl(EmployeeDocumentRepository documentRepository, EmployeeRepository employeeRepository) {
        this.documentRepository = documentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    protected JpaRepository<EmployeeDocument, Long> getRepository() {
        return documentRepository;
    }

    @Override
    protected EmployeeDocumentDTO toDTO(EmployeeDocument entity) {
        return EmployeeDocumentMapper.toDTO(entity);
    }

    @Override
    protected EmployeeDocument createEntity(EmployeeDocumentDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        EmployeeDocument doc = new EmployeeDocument();
        doc.setEmployee(employee);
        doc.setDocumentType(dto.getDocumentType());
        doc.setFilePath(dto.getFilePath());
        doc.setUploadDate(dto.getUploadDate() != null ? dto.getUploadDate() : LocalDate.now());
        return doc;
    }

    @Override
    protected void updateEntity(EmployeeDocument doc, EmployeeDocumentDTO dto) {
        doc.setDocumentType(dto.getDocumentType());
        doc.setFilePath(dto.getFilePath());
        if (dto.getUploadDate() != null) {
            doc.setUploadDate(dto.getUploadDate());
        }
    }

    @Override
    public EmployeeDocumentDTO uploadFile(Long employeeId, String documentType, org.springframework.web.multipart.MultipartFile file) {
        if (file.isEmpty()) throw new IllegalArgumentException("File is empty");
        
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        try {
            java.nio.file.Path uploadPath = java.nio.file.Paths.get(System.getProperty("user.dir"), "uploads", "documents").toAbsolutePath().normalize();
            if (!java.nio.file.Files.exists(uploadPath)) {
                java.nio.file.Files.createDirectories(uploadPath);
            }
            
            String fileName = employeeId + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            java.nio.file.Path filePath = uploadPath.resolve(fileName);
            file.transferTo(new java.io.File(filePath.toString()));
            
            EmployeeDocument doc = new EmployeeDocument();
            doc.setEmployee(employee);
            doc.setDocumentType(documentType);
            doc.setFilePath(filePath.toString());
            doc.setUploadDate(LocalDate.now());

            return EmployeeDocumentMapper.toDTO(documentRepository.save(doc));
        } catch (java.io.IOException e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }

    @Override
    public List<EmployeeDocumentDTO> getDocumentsByEmployeeId(Long employeeId) {
        return documentRepository.findByEmployeeId(employeeId).stream()
                .map(EmployeeDocumentMapper::toDTO).toList();
    }
}

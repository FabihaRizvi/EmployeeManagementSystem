package com.fabiha.ems.service;

import com.fabiha.ems.dto.EmployeeDocumentDTO;
import com.fabiha.ems.mapper.EmployeeDocumentMapper;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.model.EmployeeDocument;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.EmployeeDocumentRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeDocumentService extends AbstractBaseService<EmployeeDocument, EmployeeDocumentDTO, Long> {

    private final EmployeeDocumentRepository documentRepository;
    private final EmployeeRepository employeeRepository;

    public EmployeeDocumentService(EmployeeDocumentRepository documentRepository,
                                   EmployeeRepository employeeRepository) {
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

    public EmployeeDocumentDTO uploadFile(Long employeeId, String documentType, MultipartFile file) {
        if (file.isEmpty()) throw new IllegalArgumentException("File is empty");

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        try {
            Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads", "documents")
                    .toAbsolutePath().normalize();
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = employeeId + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            file.transferTo(new File(filePath.toString()));

            EmployeeDocument doc = new EmployeeDocument();
            doc.setEmployee(employee);
            doc.setDocumentType(documentType);
            doc.setFilePath(filePath.toString());
            doc.setUploadDate(LocalDate.now());

            return EmployeeDocumentMapper.toDTO(documentRepository.save(doc));
        } catch (IOException e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }

    public List<EmployeeDocumentDTO> getDocumentsByEmployeeId(Long employeeId) {
        return documentRepository.findByEmployeeId(employeeId).stream()
                .map(EmployeeDocumentMapper::toDTO).toList();
    }
}

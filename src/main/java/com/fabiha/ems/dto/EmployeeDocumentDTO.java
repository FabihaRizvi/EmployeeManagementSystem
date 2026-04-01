package com.fabiha.ems.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDocumentDTO {

    private Long id;
    
    @NotNull(message = "Employee ID is mandatory")
    private Long employeeId;
    
    @NotBlank(message = "Document Type is mandatory")
    private String documentType;
    
    @NotBlank(message = "File Path is mandatory")
    private String filePath;
    private LocalDate uploadDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getDocumentType() { return documentType; }
    public void setDocumentType(String documentType) { this.documentType = documentType; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public LocalDate getUploadDate() { return uploadDate; }
    public void setUploadDate(LocalDate uploadDate) { this.uploadDate = uploadDate; }
}

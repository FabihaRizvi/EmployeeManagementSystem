package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.EmployeeDocumentDTO;
import com.fabiha.ems.model.EmployeeDocument;

public class EmployeeDocumentMapper {

    private EmployeeDocumentMapper() {}

    public static EmployeeDocumentDTO toDTO(EmployeeDocument doc) {
        if (doc == null) {
            return null;
        }
        EmployeeDocumentDTO dto = new EmployeeDocumentDTO();
        dto.setId(doc.getId());
        dto.setEmployeeId(doc.getEmployee() != null ? doc.getEmployee().getId() : null);
        dto.setDocumentType(doc.getDocumentType());
        dto.setFilePath(doc.getFilePath());
        dto.setUploadDate(doc.getUploadDate());
        return dto;
    }
}

package com.fabiha.ems.service;

import com.fabiha.ems.dto.EmployeeDocumentDTO;
import java.util.List;

public interface EmployeeDocumentService extends BaseService<EmployeeDocumentDTO, Long> {
    EmployeeDocumentDTO uploadFile(Long employeeId, String documentType, org.springframework.web.multipart.MultipartFile file);
    List<EmployeeDocumentDTO> getDocumentsByEmployeeId(Long employeeId);
}

package com.fabiha.ems.service;

import com.fabiha.ems.dto.AssetAssignmentDTO;
import java.util.List;

public interface AssetAssignmentService extends BaseService<AssetAssignmentDTO, Long> {
    List<AssetAssignmentDTO> getAssignmentsByEmployee(Long employeeId);
    List<AssetAssignmentDTO> getAssignmentsByAsset(Long assetId);
}

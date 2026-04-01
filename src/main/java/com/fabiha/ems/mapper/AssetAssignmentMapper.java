package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.AssetAssignmentDTO;
import com.fabiha.ems.model.AssetAssignment;

public class AssetAssignmentMapper {

    private AssetAssignmentMapper() {}

    public static AssetAssignmentDTO toDTO(AssetAssignment assignment) {
        if (assignment == null) {
            return null;
        }
        AssetAssignmentDTO dto = new AssetAssignmentDTO();
        dto.setId(assignment.getId());
        dto.setEmployeeId(assignment.getEmployee() != null ? assignment.getEmployee().getId() : null);
        dto.setAssetId(assignment.getAsset() != null ? assignment.getAsset().getId() : null);
        dto.setAssignedDate(assignment.getAssignedDate());
        dto.setReturnDate(assignment.getReturnDate());
        dto.setStatus(assignment.getStatus());
        return dto;
    }
}

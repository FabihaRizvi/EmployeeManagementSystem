package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.LeaveTypeDTO;
import com.fabiha.ems.model.LeaveType;

public class LeaveTypeMapper {

    private LeaveTypeMapper() {}

    public static LeaveTypeDTO toDTO(LeaveType type) {
        if (type == null) {
            return null;
        }
        LeaveTypeDTO dto = new LeaveTypeDTO();
        dto.setId(type.getId());
        dto.setName(type.getName());
        dto.setMaxDays(type.getMaxDays());
        dto.setDescription(type.getDescription());
        return dto;
    }

    public static LeaveType toEntity(LeaveTypeDTO dto) {
        if (dto == null) {
            return null;
        }
        LeaveType type = new LeaveType();
        type.setId(dto.getId());
        type.setName(dto.getName());
        type.setMaxDays(dto.getMaxDays());
        type.setDescription(dto.getDescription());
        return type;
    }
}

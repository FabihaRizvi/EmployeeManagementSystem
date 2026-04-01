package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.model.Role;

public class RoleMapper {

    private RoleMapper(){}

    public static RoleDTO toDTO(Role role){

        if(role == null){
            return null;
        }

        RoleDTO dto = new RoleDTO();

        dto.setId(role.getId());
        dto.setRoleName(role.getRoleName());
        dto.setDescription(role.getDescription());

        if(role.getDepartment()!=null){
            dto.setDepartmentId(role.getDepartment().getId());
        }

        return dto;
    }
}
package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.DepartmentDTO;
import com.fabiha.ems.model.Department;

public class DepartmentMapper {

    private DepartmentMapper(){}

    public static DepartmentDTO toDTO(Department department){

        if(department == null){
            return null;
        }

        return new DepartmentDTO(
                department.getId(),
                department.getName(),
                department.getDescription()
        );
    }

    public static Department toEntity(DepartmentDTO dto){

        if(dto == null){
            return null;
        }

        Department department = new Department();
        department.setId(dto.getId());
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());

        return department;
    }
}
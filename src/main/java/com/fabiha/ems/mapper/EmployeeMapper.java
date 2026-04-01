package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.EmployeeDTO;
import com.fabiha.ems.model.Employee;

public class EmployeeMapper {

    private EmployeeMapper(){}

    public static EmployeeDTO toDTO(Employee employee){

        if(employee == null){
            return null;
        }

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());
        dto.setCnic(employee.getCnic());
        dto.setDateOfBirth(employee.getDateOfBirth());
        dto.setGender(employee.getGender());
        dto.setAddress(employee.getAddress());
        dto.setEmploymentType(employee.getEmploymentType());
        dto.setJoiningDate(employee.getJoiningDate());
        dto.setStatus(employee.getStatus());

        if(employee.getDepartment()!=null)
            dto.setDepartmentId(employee.getDepartment().getId());

        if(employee.getRole()!=null)
            dto.setRoleId(employee.getRole().getId());

        if(employee.getManager()!=null)
            dto.setManagerId(employee.getManager().getId());

        return dto;
    }
}
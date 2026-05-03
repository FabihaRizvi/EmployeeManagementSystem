package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.DepartmentDTO;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.mapper.DepartmentMapper;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.service.DepartmentService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl extends AbstractBaseServiceImpl<Department, DepartmentDTO, Long> implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository){
        this.departmentRepository = departmentRepository;
    }

    @Override
    protected JpaRepository<Department, Long> getRepository() {
        return departmentRepository;
    }

    @Override
    protected DepartmentDTO toDTO(Department entity) {
        return DepartmentMapper.toDTO(entity);
    }

    @Override
    protected Department createEntity(DepartmentDTO dto) {
        if(departmentRepository.existsByName(dto.getName())){
            throw new IllegalArgumentException("Department already exists");
        }
        return DepartmentMapper.toEntity(dto);
    }

    @Override
    protected void updateEntity(Department entity, DepartmentDTO dto) {
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
    }
}
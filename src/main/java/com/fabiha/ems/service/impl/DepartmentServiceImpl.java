package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.DepartmentDTO;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.mapper.DepartmentMapper;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.service.DepartmentService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository){
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentDTO create(DepartmentDTO dto){

        if(departmentRepository.existsByName(dto.getName())){
            throw new IllegalArgumentException("Department already exists");
        }

        Department department = DepartmentMapper.toEntity(dto);

        Department saved = departmentRepository.save(department);

        return DepartmentMapper.toDTO(saved);
    }

    @Override
    public DepartmentDTO getById(Long id){

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id " + id));

        return DepartmentMapper.toDTO(department);
    }

    @Override
    public List<DepartmentDTO> getAll(){

        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDTO update(Long id, DepartmentDTO dto){

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id " + id));

        department.setName(dto.getName());
        department.setDescription(dto.getDescription());

        Department updated = departmentRepository.save(department);

        return DepartmentMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id){

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id " + id));

        departmentRepository.delete(department);
    }
}
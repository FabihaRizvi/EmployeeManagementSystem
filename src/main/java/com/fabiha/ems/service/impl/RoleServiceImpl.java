package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.model.Role;
import com.fabiha.ems.mapper.RoleMapper;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.repository.RoleRepository;
import com.fabiha.ems.service.RoleService;
import com.fabiha.ems.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;

    public RoleServiceImpl(RoleRepository roleRepository,
                           DepartmentRepository departmentRepository) {

        this.roleRepository = roleRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public RoleDTO create(RoleDTO dto) {

        if(roleRepository.existsByRoleName(dto.getRoleName())){
            throw new IllegalArgumentException("Role already exists");
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        Role role = new Role();

        role.setRoleName(dto.getRoleName());
        role.setDescription(dto.getDescription());
        role.setDepartment(department);

        Role saved = roleRepository.save(role);

        return RoleMapper.toDTO(saved);
    }

    @Override
    public RoleDTO getById(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found"));

        return RoleMapper.toDTO(role);
    }

    @Override
    public List<RoleDTO> getAll() {

        return roleRepository.findAll()
                .stream()
                .map(RoleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoleDTO update(Long id, RoleDTO dto) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found"));

        role.setRoleName(dto.getRoleName());
        role.setDescription(dto.getDescription());

        Role updated = roleRepository.save(role);

        return RoleMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found"));

        roleRepository.delete(role);
    }
}
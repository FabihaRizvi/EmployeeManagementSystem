package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.model.Role;
import com.fabiha.ems.mapper.RoleMapper;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.repository.RoleRepository;
import com.fabiha.ems.service.RoleService;
import com.fabiha.ems.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends AbstractBaseServiceImpl<Role, RoleDTO, Long> implements RoleService {

    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;

    public RoleServiceImpl(RoleRepository roleRepository,
                           DepartmentRepository departmentRepository) {

        this.roleRepository = roleRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    protected JpaRepository<Role, Long> getRepository() {
        return roleRepository;
    }

    @Override
    protected RoleDTO toDTO(Role entity) {
        return RoleMapper.toDTO(entity);
    }

    @Override
    protected Role createEntity(RoleDTO dto) {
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
        return role;
    }

    @Override
    protected void updateEntity(Role entity, RoleDTO dto) {
        entity.setRoleName(dto.getRoleName());
        entity.setDescription(dto.getDescription());
    }
}
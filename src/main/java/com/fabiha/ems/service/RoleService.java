package com.fabiha.ems.service;

import com.fabiha.ems.dto.RoleDTO;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.mapper.RoleMapper;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.model.Role;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.repository.RoleRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleService extends AbstractBaseService<Role, RoleDTO, Long> {

    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public RoleService(RoleRepository roleRepository,
                       DepartmentRepository departmentRepository,
                       EmployeeRepository employeeRepository) {
        this.roleRepository = roleRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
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
        if (roleRepository.existsByRoleName(dto.getRoleName())) {
            throw new IllegalArgumentException("Role already exists");
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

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

    @Override
    public List<RoleDTO> getAll() {
        return roleRepository.findAllByStatus("ACTIVE")
                .stream()
                .map(RoleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        if (employeeRepository.existsByRoleIdAndStatusNot(id, "DELETED")) {
            throw new IllegalArgumentException(
                    "Cannot delete role , active employees are assigned to it. Reassign them first."
            );
        }

        role.setStatus("INACTIVE");
        roleRepository.save(role);
    }
}

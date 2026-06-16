package com.fabiha.ems.service;

import com.fabiha.ems.dto.DepartmentDTO;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.mapper.DepartmentMapper;
import com.fabiha.ems.model.Department;
import com.fabiha.ems.repository.DepartmentRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService extends AbstractBaseService<Department, DepartmentDTO, Long> {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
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
        if (departmentRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Department already exists");
        }
        return DepartmentMapper.toEntity(dto);
    }

    @Override
    protected void updateEntity(Department entity, DepartmentDTO dto) {
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
    }

    @Override
    public List<DepartmentDTO> getAll() {
        return departmentRepository.findAllByStatus("ACTIVE")
                .stream()
                .map(DepartmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        if (employeeRepository.existsByDepartmentIdAndStatusNot(id, "DELETED")) {
            throw new IllegalArgumentException(
                    "Cannot delete department, active employees are assigned to it. Reassign them first."
            );
        }

        department.setStatus("INACTIVE");
        departmentRepository.save(department);
    }
}
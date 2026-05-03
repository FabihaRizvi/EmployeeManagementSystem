package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.EmployeeDTO;
import com.fabiha.ems.model.*;
import com.fabiha.ems.mapper.EmployeeMapper;
import com.fabiha.ems.repository.*;
import com.fabiha.ems.service.EmployeeService;
import com.fabiha.ems.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl extends AbstractBaseServiceImpl<Employee, EmployeeDTO, Long> implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final RoleRepository roleRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               DepartmentRepository departmentRepository,
                               RoleRepository roleRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    protected JpaRepository<Employee, Long> getRepository() {
        return employeeRepository;
    }

    @Override
    protected EmployeeDTO toDTO(Employee entity) {
        return EmployeeMapper.toDTO(entity);
    }

    @Override
    protected Employee createEntity(EmployeeDTO dto) {
        if(employeeRepository.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email already exists");

        if(employeeRepository.existsByCnic(dto.getCnic()))
            throw new IllegalArgumentException("CNIC already exists");

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        Role role = roleRepository.findById(dto.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setCnic(dto.getCnic());
        employee.setDateOfBirth(dto.getDateOfBirth());
        employee.setGender(dto.getGender());
        employee.setAddress(dto.getAddress());
        employee.setEmploymentType(dto.getEmploymentType());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setStatus(dto.getStatus());

        employee.setDepartment(department);
        employee.setRole(role);

        if(dto.getManagerId()!=null){
            Employee manager = employeeRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
            employee.setManager(manager);
        }

        return employee;
    }

    @Override
    protected void updateEntity(Employee entity, EmployeeDTO dto) {
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setPhone(dto.getPhone());
        entity.setAddress(dto.getAddress());
        entity.setStatus(dto.getStatus());
    }
}
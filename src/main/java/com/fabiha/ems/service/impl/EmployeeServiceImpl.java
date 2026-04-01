package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.EmployeeDTO;
import com.fabiha.ems.model.*;
import com.fabiha.ems.mapper.EmployeeMapper;
import com.fabiha.ems.repository.*;
import com.fabiha.ems.service.EmployeeService;
import com.fabiha.ems.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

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
    public EmployeeDTO create(EmployeeDTO dto) {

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

        Employee saved = employeeRepository.save(employee);

        return EmployeeMapper.toDTO(saved);
    }

    @Override
    public EmployeeDTO getById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        return EmployeeMapper.toDTO(employee);
    }

    @Override
    public List<EmployeeDTO> getAll() {

        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO update(Long id, EmployeeDTO dto) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setPhone(dto.getPhone());
        employee.setAddress(dto.getAddress());
        employee.setStatus(dto.getStatus());

        Employee updated = employeeRepository.save(employee);

        return EmployeeMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employeeRepository.delete(employee);
    }
}
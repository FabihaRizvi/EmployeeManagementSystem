package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.AssetAssignmentDTO;
import com.fabiha.ems.mapper.AssetAssignmentMapper;
import com.fabiha.ems.model.Asset;
import com.fabiha.ems.model.AssetAssignment;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.AssetAssignmentRepository;
import com.fabiha.ems.repository.AssetRepository;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.service.AssetAssignmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssetAssignmentServiceImpl implements AssetAssignmentService {

    private final AssetAssignmentRepository assignmentRepository;
    private final EmployeeRepository employeeRepository;
    private final AssetRepository assetRepository;

    public AssetAssignmentServiceImpl(AssetAssignmentRepository assignmentRepository,
                                      EmployeeRepository employeeRepository,
                                      AssetRepository assetRepository) {
        this.assignmentRepository = assignmentRepository;
        this.employeeRepository = employeeRepository;
        this.assetRepository = assetRepository;
    }

    @Override
    public AssetAssignmentDTO create(AssetAssignmentDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Asset asset = assetRepository.findById(dto.getAssetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        AssetAssignment assignment = new AssetAssignment();
        assignment.setEmployee(employee);
        assignment.setAsset(asset);
        assignment.setAssignedDate(dto.getAssignedDate() != null ? dto.getAssignedDate() : LocalDate.now());
        assignment.setReturnDate(dto.getReturnDate());
        assignment.setStatus(dto.getStatus() != null ? dto.getStatus() : "ASSIGNED");

        asset.setStatus("IN_USE");
        assetRepository.save(asset);

        return AssetAssignmentMapper.toDTO(assignmentRepository.save(assignment));
    }

    @Override
    public AssetAssignmentDTO getById(Long id) {
        return AssetAssignmentMapper.toDTO(assignmentRepository.findById(id).orElseThrow());
    }

    @Override
    public List<AssetAssignmentDTO> getAll() {
        return assignmentRepository.findAll().stream().map(AssetAssignmentMapper::toDTO).toList();
    }

    @Override
    public AssetAssignmentDTO update(Long id, AssetAssignmentDTO dto) {
        AssetAssignment assignment = assignmentRepository.findById(id).orElseThrow();
        assignment.setReturnDate(dto.getReturnDate());
        assignment.setStatus(dto.getStatus());
        
        if ("RETURNED".equalsIgnoreCase(dto.getStatus())) {
            Asset asset = assignment.getAsset();
            asset.setStatus("AVAILABLE");
            assetRepository.save(asset);
        }

        return AssetAssignmentMapper.toDTO(assignmentRepository.save(assignment));
    }

    @Override
    public void delete(Long id) {
        assignmentRepository.deleteById(id);
    }

    @Override
    public List<AssetAssignmentDTO> getAssignmentsByEmployee(Long employeeId) {
        return assignmentRepository.findByEmployeeId(employeeId).stream()
                .map(AssetAssignmentMapper::toDTO).toList();
    }

    @Override
    public List<AssetAssignmentDTO> getAssignmentsByAsset(Long assetId) {
        return assignmentRepository.findByAssetId(assetId).stream()
                .map(AssetAssignmentMapper::toDTO).toList();
    }
}

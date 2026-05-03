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
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssetAssignmentServiceImpl extends AbstractBaseServiceImpl<AssetAssignment, AssetAssignmentDTO, Long> implements AssetAssignmentService {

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
    protected JpaRepository<AssetAssignment, Long> getRepository() {
        return assignmentRepository;
    }

    @Override
    protected AssetAssignmentDTO toDTO(AssetAssignment entity) {
        return AssetAssignmentMapper.toDTO(entity);
    }

    @Override
    protected AssetAssignment createEntity(AssetAssignmentDTO dto) {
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

        return assignment;
    }

    @Override
    protected void updateEntity(AssetAssignment assignment, AssetAssignmentDTO dto) {
        assignment.setReturnDate(dto.getReturnDate());
        assignment.setStatus(dto.getStatus());
        
        if ("RETURNED".equalsIgnoreCase(dto.getStatus())) {
            Asset asset = assignment.getAsset();
            asset.setStatus("AVAILABLE");
            assetRepository.save(asset);
        }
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

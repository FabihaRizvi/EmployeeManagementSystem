package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.LeaveTypeDTO;
import com.fabiha.ems.mapper.LeaveTypeMapper;
import com.fabiha.ems.model.LeaveType;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.LeaveTypeRepository;
import com.fabiha.ems.service.LeaveTypeService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private final LeaveTypeRepository repo;

    public LeaveTypeServiceImpl(LeaveTypeRepository repo) {
        this.repo = repo;
    }

    @Override
    public LeaveTypeDTO create(LeaveTypeDTO dto) {
        LeaveType type = new LeaveType();
        type.setName(dto.getName());
        type.setMaxDays(dto.getMaxDays());
        type.setDescription(dto.getDescription());

        return LeaveTypeMapper.toDTO(repo.save(type));
    }

    @Override
    public LeaveTypeDTO getById(Long id) {
        LeaveType t = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveType not found"));
        return LeaveTypeMapper.toDTO(t);
    }

    @Override
    public List<LeaveTypeDTO> getAll() {
        return repo.findAll().stream().map(LeaveTypeMapper::toDTO).toList();
    }

    @Override
    public LeaveTypeDTO update(Long id, LeaveTypeDTO dto) {
        LeaveType t = repo.findById(id).orElseThrow();
        t.setName(dto.getName());
        t.setMaxDays(dto.getMaxDays());
        t.setDescription(dto.getDescription());
        return LeaveTypeMapper.toDTO(repo.save(t));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

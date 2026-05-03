package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.LeaveTypeDTO;
import com.fabiha.ems.mapper.LeaveTypeMapper;
import com.fabiha.ems.model.LeaveType;
import com.fabiha.ems.repository.LeaveTypeRepository;
import com.fabiha.ems.service.LeaveTypeService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class LeaveTypeServiceImpl extends AbstractBaseServiceImpl<LeaveType, LeaveTypeDTO, Long> implements LeaveTypeService {

    private final LeaveTypeRepository repo;

    public LeaveTypeServiceImpl(LeaveTypeRepository repo) {
        this.repo = repo;
    }

    @Override
    protected JpaRepository<LeaveType, Long> getRepository() {
        return repo;
    }

    @Override
    protected LeaveTypeDTO toDTO(LeaveType entity) {
        return LeaveTypeMapper.toDTO(entity);
    }

    @Override
    protected LeaveType createEntity(LeaveTypeDTO dto) {
        LeaveType type = new LeaveType();
        type.setName(dto.getName());
        type.setMaxDays(dto.getMaxDays());
        type.setDescription(dto.getDescription());
        return type;
    }

    @Override
    protected void updateEntity(LeaveType entity, LeaveTypeDTO dto) {
        entity.setName(dto.getName());
        entity.setMaxDays(dto.getMaxDays());
        entity.setDescription(dto.getDescription());
    }
}

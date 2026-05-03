package com.fabiha.ems.service.impl;

import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.service.BaseService;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractBaseServiceImpl<ENTITY, DTO, ID> implements BaseService<DTO, ID> {

    protected abstract JpaRepository<ENTITY, ID> getRepository();
    protected abstract DTO toDTO(ENTITY entity);
    protected abstract ENTITY createEntity(DTO dto);
    protected abstract void updateEntity(ENTITY entity, DTO dto);

    @Override
    public DTO create(DTO dto) {
        ENTITY entity = createEntity(dto);
        ENTITY saved = getRepository().save(entity);
        return toDTO(saved);
    }

    @Override
    public DTO getById(ID id) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return toDTO(entity);
    }

    @Override
    public List<DTO> getAll() {
        return getRepository().findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DTO update(ID id, DTO dto) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        updateEntity(entity, dto);
        ENTITY updated = getRepository().save(entity);
        return toDTO(updated);
    }

    @Override
    public void delete(ID id) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        getRepository().delete(entity);
    }
}

package com.fabiha.ems.service;
import com.fabiha.ems.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractBaseService<ENTITY, DTO, ID> {

    protected abstract JpaRepository<ENTITY, ID> getRepository();
    protected abstract DTO toDTO(ENTITY entity);
    protected abstract ENTITY createEntity(DTO dto);
    protected abstract void updateEntity(ENTITY entity, DTO dto);

    public DTO create(DTO dto) {
        ENTITY entity = createEntity(dto);
        ENTITY saved = getRepository().save(entity);
        return toDTO(saved);
    }

    public DTO getById(ID id) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return toDTO(entity);
    }

    public List<DTO> getAll() {
        return getRepository().findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public DTO update(ID id, DTO dto) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        updateEntity(entity, dto);
        ENTITY updated = getRepository().save(entity);
        return toDTO(updated);
    }

    public void delete(ID id) {
        ENTITY entity = getRepository().findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        getRepository().delete(entity);
    }
}

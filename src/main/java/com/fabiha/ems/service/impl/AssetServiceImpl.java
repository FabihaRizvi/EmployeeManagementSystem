package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.AssetDTO;
import com.fabiha.ems.mapper.AssetMapper;
import com.fabiha.ems.model.Asset;
import com.fabiha.ems.repository.AssetRepository;
import com.fabiha.ems.service.AssetService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AssetServiceImpl extends AbstractBaseServiceImpl<Asset, AssetDTO, Long> implements AssetService {

    private final AssetRepository assetRepository;

    public AssetServiceImpl(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Override
    protected JpaRepository<Asset, Long> getRepository() {
        return assetRepository;
    }

    @Override
    protected AssetDTO toDTO(Asset entity) {
        return AssetMapper.toDTO(entity);
    }

    @Override
    protected Asset createEntity(AssetDTO dto) {
        return AssetMapper.toEntity(dto);
    }

    @Override
    protected void updateEntity(Asset entity, AssetDTO dto) {
        entity.setAssetName(dto.getAssetName());
        entity.setCategory(dto.getCategory());
        entity.setStatus(dto.getStatus());
    }
}

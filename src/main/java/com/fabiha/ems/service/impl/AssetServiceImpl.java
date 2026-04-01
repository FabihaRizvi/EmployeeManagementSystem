package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.AssetDTO;
import com.fabiha.ems.mapper.AssetMapper;
import com.fabiha.ems.model.Asset;
import com.fabiha.ems.repository.AssetRepository;
import com.fabiha.ems.service.AssetService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;

    public AssetServiceImpl(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Override
    public AssetDTO create(AssetDTO dto) {
        Asset asset = AssetMapper.toEntity(dto);
        return AssetMapper.toDTO(assetRepository.save(asset));
    }

    @Override
    public AssetDTO getById(Long id) {
        return AssetMapper.toDTO(assetRepository.findById(id).orElseThrow());
    }

    @Override
    public List<AssetDTO> getAll() {
        return assetRepository.findAll().stream().map(AssetMapper::toDTO).toList();
    }

    @Override
    public AssetDTO update(Long id, AssetDTO dto) {
        Asset asset = assetRepository.findById(id).orElseThrow();
        asset.setAssetName(dto.getAssetName());
        asset.setSerialNumber(dto.getSerialNumber());
        asset.setCategory(dto.getCategory());
        asset.setStatus(dto.getStatus());
        asset.setPurchaseDate(dto.getPurchaseDate());
        return AssetMapper.toDTO(assetRepository.save(asset));
    }

    @Override
    public void delete(Long id) {
        assetRepository.deleteById(id);
    }
}

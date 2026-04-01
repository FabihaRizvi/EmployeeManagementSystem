package com.fabiha.ems.mapper;

import com.fabiha.ems.dto.AssetDTO;
import com.fabiha.ems.model.Asset;

public class AssetMapper {

    private AssetMapper() {}

    public static AssetDTO toDTO(Asset asset) {
        if (asset == null) {
            return null;
        }
        AssetDTO dto = new AssetDTO();
        dto.setId(asset.getId());
        dto.setAssetName(asset.getAssetName());
        dto.setSerialNumber(asset.getSerialNumber());
        dto.setCategory(asset.getCategory());
        dto.setStatus(asset.getStatus());
        dto.setPurchaseDate(asset.getPurchaseDate());
        return dto;
    }

    public static Asset toEntity(AssetDTO dto) {
        if (dto == null) {
            return null;
        }
        Asset asset = new Asset();
        asset.setId(dto.getId());
        asset.setAssetName(dto.getAssetName());
        asset.setSerialNumber(dto.getSerialNumber());
        asset.setCategory(dto.getCategory());
        asset.setStatus(dto.getStatus());
        asset.setPurchaseDate(dto.getPurchaseDate());
        return asset;
    }
}

package com.fabiha.ems.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

public class AssetDTO {

    private Long id;
    
    @NotBlank(message = "Asset name is required")
    private String assetName;
    
    private String category;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }


    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

}

package com.fabiha.ems.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

public class AssetDTO {

    private Long id;
    
    @NotBlank(message = "Asset name is required")
    private String assetName;
    
    @NotBlank(message = "Serial number is required")
    private String serialNumber;
    private String category;
    private String status;
    private LocalDate purchaseDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
}

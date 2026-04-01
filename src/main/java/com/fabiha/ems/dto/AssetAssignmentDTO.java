package com.fabiha.ems.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;

public class AssetAssignmentDTO {

    private Long id;
    
    @NotNull(message = "Employee ID is mandatory")
    private Long employeeId;
    
    @NotNull(message = "Asset ID is mandatory")
    private Long assetId;
    
    private LocalDate assignedDate;
    private LocalDate returnDate;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Long getAssetId() { return assetId; }
    public void setAssetId(Long assetId) { this.assetId = assetId; }

    public LocalDate getAssignedDate() { return assignedDate; }
    public void setAssignedDate(LocalDate assignedDate) { this.assignedDate = assignedDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

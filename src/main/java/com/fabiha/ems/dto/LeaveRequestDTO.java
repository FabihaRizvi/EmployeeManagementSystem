package com.fabiha.ems.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LeaveRequestDTO {
    private Long id;
    
    @NotNull(message = "Employee ID is mandatory")
    private Long employeeId;
    
    @NotNull(message = "Leave Type is mandatory")
    private Long leaveTypeId;
    
    @NotNull(message = "Start Date is mandatory")
    private LocalDate startDate;
    
    @NotNull(message = "End Date is mandatory")
    private LocalDate endDate;
    
    @NotBlank(message = "Reason is mandatory")
    private String reason;
    private String status;
    private Long approvedById;
    private LocalDate appliedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getLeaveTypeId() {
        return leaveTypeId;
    }

    public void setLeaveTypeId(Long leaveTypeId) {
        this.leaveTypeId = leaveTypeId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

//    public Long getApprovedById() {
//        return approvedById;
//    }

    public void setApprovedById(Long approvedById) {
        this.approvedById = approvedById;
    }

//    public LocalDate getAppliedDate() {
//        return appliedDate;
//    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }
}

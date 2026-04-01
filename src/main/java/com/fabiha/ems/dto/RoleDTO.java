package com.fabiha.ems.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoleDTO {

    private Long id;

    @NotBlank
    private String roleName;

    private String description;

    @NotNull
    private Long departmentId;

    public RoleDTO() {}

    public Long getId() {
        return id;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getDescription() {
        return description;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}
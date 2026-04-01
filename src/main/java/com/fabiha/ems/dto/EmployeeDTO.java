package com.fabiha.ems.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class EmployeeDTO {

    private Long id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Email
    @NotBlank
    private String email;

    private String phone;

    @NotBlank
    private String cnic;

    private LocalDate dateOfBirth;

    private String gender;

    private String address;

    @NotBlank
    private String employmentType;

    private LocalDate joiningDate;

    private String status;

    @NotNull
    private Long departmentId;

    @NotNull
    private Long roleId;

    private Long managerId;

    public EmployeeDTO(){}

    public Long getId() { return id; }

    public String getFirstName() { return firstName; }

    public String getLastName() { return lastName; }

    public String getEmail() { return email; }

    public String getPhone() { return phone; }

    public String getCnic() { return cnic; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }

    public String getGender() { return gender; }

    public String getAddress() { return address; }

    public String getEmploymentType() { return employmentType; }

    public LocalDate getJoiningDate() { return joiningDate; }

    public String getStatus() { return status; }

    public Long getDepartmentId() { return departmentId; }

    public Long getRoleId() { return roleId; }

    public Long getManagerId() { return managerId; }

    public void setId(Long id) { this.id = id; }

    public void setFirstName(String firstName) { this.firstName = firstName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public void setEmail(String email) { this.email = email; }

    public void setPhone(String phone) { this.phone = phone; }

    public void setCnic(String cnic) { this.cnic = cnic; }

    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public void setGender(String gender) { this.gender = gender; }

    public void setAddress(String address) { this.address = address; }

    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }

    public void setStatus(String status) { this.status = status; }

    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public void setRoleId(Long roleId) { this.roleId = roleId; }

    public void setManagerId(Long managerId) { this.managerId = managerId; }
}
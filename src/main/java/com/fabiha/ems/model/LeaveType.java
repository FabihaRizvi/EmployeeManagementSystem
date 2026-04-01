package com.fabiha.ems.model;

import jakarta.persistence.*;

@Entity
@Table(name = "leave_types")
public class LeaveType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private int maxDays;

    @Column(length = 255)
    private String description;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxDays() {
        return maxDays;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

package com.fabiha.ems.repository;

import com.fabiha.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByCnic(String cnic);
}
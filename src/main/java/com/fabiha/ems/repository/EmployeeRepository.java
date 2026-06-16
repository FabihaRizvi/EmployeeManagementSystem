package com.fabiha.ems.repository;

import com.fabiha.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByCnic(String cnic);

    List<Employee> findAllByStatusNot(String status);

    boolean existsByDepartmentIdAndStatusNot(Long departmentId, String status);

    boolean existsByRoleIdAndStatusNot(Long roleId, String status);
}
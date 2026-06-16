package com.fabiha.ems.repository;

import com.fabiha.ems.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {

    boolean existsByRoleName(String roleName);
    List<Role> findAllByStatus(String status);
}

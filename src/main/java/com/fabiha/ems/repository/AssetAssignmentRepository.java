package com.fabiha.ems.repository;

import com.fabiha.ems.model.AssetAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssetAssignmentRepository extends JpaRepository<AssetAssignment, Long> {
    List<AssetAssignment> findByEmployeeId(Long employeeId);
    List<AssetAssignment> findByAssetId(Long assetId);
}

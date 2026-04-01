package com.fabiha.ems.repository;

import com.fabiha.ems.model.LeaveRequest;
import com.fabiha.ems.model.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployeeIdAndStatus(Long employeeId, LeaveStatus status);

    List<LeaveRequest> findByEmployeeDepartmentIdAndStatus(Long departmentId, LeaveStatus status);
}

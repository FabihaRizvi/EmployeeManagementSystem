package com.fabiha.ems.service;

import com.fabiha.ems.dto.LeaveRequestDTO;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.mapper.LeaveRequestMapper;
import com.fabiha.ems.model.*;
import com.fabiha.ems.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.temporal.ChronoUnit;

@Service
public class LeaveRequestService extends AbstractBaseService<LeaveRequest, LeaveRequestDTO, Long> {

    private final LeaveRequestRepository repo;
    private final EmployeeRepository employeeRepo;
    private final LeaveTypeRepository leaveTypeRepo;
    private final UserRepository userRepository;

    public LeaveRequestService(LeaveRequestRepository repo,
                               EmployeeRepository employeeRepo,
                               LeaveTypeRepository leaveTypeRepo,
                               UserRepository userRepository) {
        this.repo = repo;
        this.employeeRepo = employeeRepo;
        this.leaveTypeRepo = leaveTypeRepo;
        this.userRepository = userRepository;
    }

    @Override
    protected JpaRepository<LeaveRequest, Long> getRepository() {
        return repo;
    }

    @Override
    protected LeaveRequestDTO toDTO(LeaveRequest entity) {
        return LeaveRequestMapper.toDTO(entity);
    }

    @Override
    protected LeaveRequest createEntity(LeaveRequestDTO dto) {
        Employee emp = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        LeaveType type = leaveTypeRepo.findById(dto.getLeaveTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("LeaveType not found"));

        LeaveRequest req = new LeaveRequest();
        req.setEmployee(emp);
        req.setLeaveType(type);
        req.setStartDate(dto.getStartDate());
        req.setEndDate(dto.getEndDate());
        req.setReason(dto.getReason());
        req.setStatus(LeaveStatus.PENDING);
        req.setAppliedDate(LocalDate.now());
        return req;
    }

    @Override
    protected void updateEntity(LeaveRequest req, LeaveRequestDTO dto) {
        req.setStatus(LeaveStatus.valueOf(dto.getStatus()));
    }

    public LeaveRequestDTO approveRequest(Long id, Long managerId, String status) {
        LeaveRequest req = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found"));

        Employee manager = employeeRepo.findById(managerId)
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));

        boolean isManager = userRepository.findByEmail(manager.getEmail())
                .map(u -> "MANAGER".equals(u.getRole()))
                .orElse(false);

        if (!isManager) {
            throw new IllegalArgumentException("Only a Manager can approve or reject leave requests.");
        }

        String upperStatus = status.toUpperCase();
        if (!upperStatus.equals("APPROVED") && !upperStatus.equals("REJECTED")) {
            throw new IllegalArgumentException("Status must be APPROVED or REJECTED");
        }

        req.setStatus(LeaveStatus.valueOf(upperStatus));
        req.setApprovedBy(manager);
        return LeaveRequestMapper.toDTO(repo.save(req));
    }

    public Map<String, Integer> getLeaveBalance(Long employeeId) {
        List<LeaveType> allTypes = leaveTypeRepo.findAll();
        List<LeaveRequest> approvedLeaves = repo.findByEmployeeIdAndStatus(employeeId, LeaveStatus.APPROVED);

        Map<String, Integer> balances = new HashMap<>();
        for (LeaveType type : allTypes) {
            balances.put(type.getName(), type.getMaxDays());
        }
        for (LeaveRequest req : approvedLeaves) {
            String typeName = req.getLeaveType().getName();
            int days = (int) ChronoUnit.DAYS
                    .between(req.getStartDate(), req.getEndDate()) + 1;
            balances.put(typeName, balances.getOrDefault(typeName, 0) - days);
        }
        return balances;
    }

    public List<LeaveRequestDTO> getDepartmentLeaveCalendar(Long departmentId) {
        return repo.findByEmployeeDepartmentIdAndStatus(departmentId, LeaveStatus.APPROVED)
                .stream().map(LeaveRequestMapper::toDTO).toList();
    }
}

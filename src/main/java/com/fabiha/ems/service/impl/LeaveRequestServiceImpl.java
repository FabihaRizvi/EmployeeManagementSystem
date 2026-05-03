package com.fabiha.ems.service.impl;

import com.fabiha.ems.dto.LeaveRequestDTO;
import com.fabiha.ems.mapper.LeaveRequestMapper;
import com.fabiha.ems.model.Employee;
import com.fabiha.ems.model.LeaveRequest;
import com.fabiha.ems.model.LeaveStatus;
import com.fabiha.ems.model.LeaveType;
import com.fabiha.ems.repository.EmployeeRepository;
import com.fabiha.ems.exception.ResourceNotFoundException;
import com.fabiha.ems.repository.LeaveRequestRepository;
import com.fabiha.ems.repository.LeaveTypeRepository;
import com.fabiha.ems.service.LeaveRequestService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;

@Service
public class LeaveRequestServiceImpl extends AbstractBaseServiceImpl<LeaveRequest, LeaveRequestDTO, Long> implements LeaveRequestService {

    private final LeaveRequestRepository repo;
    private final EmployeeRepository employeeRepo;
    private final LeaveTypeRepository leaveTypeRepo;

    public LeaveRequestServiceImpl(LeaveRequestRepository repo,
            EmployeeRepository employeeRepo,
            LeaveTypeRepository leaveTypeRepo) {
        this.repo = repo;
        this.employeeRepo = employeeRepo;
        this.leaveTypeRepo = leaveTypeRepo;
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

    @Override
    public LeaveRequestDTO approveRequest(Long id, Long managerId, String status) {
        LeaveRequest req = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found"));
        Employee manager = employeeRepo.findById(managerId)
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
        req.setStatus(LeaveStatus.valueOf(status.toUpperCase()));
        req.setApprovedBy(manager);
        return LeaveRequestMapper.toDTO(repo.save(req));
    }

    @Override
    public Map<String, Integer> getLeaveBalance(Long employeeId) {
        List<LeaveType> allTypes = leaveTypeRepo.findAll();
        List<LeaveRequest> approvedLeaves = repo.findByEmployeeIdAndStatus(employeeId, LeaveStatus.APPROVED);

        Map<String, Integer> balances = new HashMap<>();
        for (LeaveType type : allTypes) {
            balances.put(type.getName(), type.getMaxDays());
        }

        for (LeaveRequest req : approvedLeaves) {
            String typeName = req.getLeaveType().getName();
            int days = (int) java.time.temporal.ChronoUnit.DAYS.between(req.getStartDate(), req.getEndDate()) + 1;
            balances.put(typeName, balances.getOrDefault(typeName, 0) - days);
        }

        return balances;
    }

    @Override
    public List<LeaveRequestDTO> getDepartmentLeaveCalendar(Long departmentId) {
        return repo.findByEmployeeDepartmentIdAndStatus(departmentId, LeaveStatus.APPROVED)
                .stream().map(LeaveRequestMapper::toDTO).toList();
    }
}

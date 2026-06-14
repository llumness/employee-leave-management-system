package com.nicholas.leave.service;

import com.nicholas.leave.dto.CreateLeaveRequest;
import com.nicholas.leave.dto.LeaveDecisionRequest;
import com.nicholas.leave.entity.Employee;
import com.nicholas.leave.entity.LeaveRequest;
import com.nicholas.leave.entity.LeaveStatus;
import com.nicholas.leave.exception.ResourceNotFoundException;
import com.nicholas.leave.repository.EmployeeRepository;
import com.nicholas.leave.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveRequest createLeaveRequest(CreateLeaveRequest request) {
        if (request.endDate().isBefore(request.startDate())) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        Employee employee = employeeRepository.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + request.employeeId()));

        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setStartDate(request.startDate());
        leaveRequest.setEndDate(request.endDate());
        leaveRequest.setLeaveType(request.leaveType());
        leaveRequest.setReason(request.reason());
        leaveRequest.setStatus(LeaveStatus.PENDING);
        return leaveRequestRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    public List<LeaveRequest> getLeaveRequestsByEmployee(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }

    public List<LeaveRequest> getPendingLeaveRequests() {
        return leaveRequestRepository.findByStatus(LeaveStatus.PENDING);
    }

    public LeaveRequest approveLeave(Long id, LeaveDecisionRequest request) {
        LeaveRequest leaveRequest = findLeaveRequest(id);
        leaveRequest.setStatus(LeaveStatus.APPROVED);
        leaveRequest.setDecisionComment(request.comment());
        return leaveRequestRepository.save(leaveRequest);
    }

    public LeaveRequest rejectLeave(Long id, LeaveDecisionRequest request) {
        LeaveRequest leaveRequest = findLeaveRequest(id);
        leaveRequest.setStatus(LeaveStatus.REJECTED);
        leaveRequest.setDecisionComment(request.comment());
        return leaveRequestRepository.save(leaveRequest);
    }

    private LeaveRequest findLeaveRequest(Long id) {
        return leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));
    }
}

package com.nicholas.leave.controller;

import com.nicholas.leave.dto.CreateLeaveRequest;
import com.nicholas.leave.dto.LeaveDecisionRequest;
import com.nicholas.leave.entity.LeaveRequest;
import com.nicholas.leave.service.LeaveRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
@RequiredArgsConstructor
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeaveRequest createLeaveRequest(@Valid @RequestBody CreateLeaveRequest request) {
        return leaveRequestService.createLeaveRequest(request);
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestService.getAllLeaveRequests();
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getLeaveRequestsByEmployee(@PathVariable Long employeeId) {
        return leaveRequestService.getLeaveRequestsByEmployee(employeeId);
    }

    @GetMapping("/pending")
    public List<LeaveRequest> getPendingLeaveRequests() {
        return leaveRequestService.getPendingLeaveRequests();
    }

    @PatchMapping("/{id}/approve")
    public LeaveRequest approveLeave(@PathVariable Long id, @Valid @RequestBody LeaveDecisionRequest request) {
        return leaveRequestService.approveLeave(id, request);
    }

    @PatchMapping("/{id}/reject")
    public LeaveRequest rejectLeave(@PathVariable Long id, @Valid @RequestBody LeaveDecisionRequest request) {
        return leaveRequestService.rejectLeave(id, request);
    }
}

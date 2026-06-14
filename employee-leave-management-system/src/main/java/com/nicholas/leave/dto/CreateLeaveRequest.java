package com.nicholas.leave.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateLeaveRequest(
        @NotNull Long employeeId,
        @FutureOrPresent LocalDate startDate,
        @FutureOrPresent LocalDate endDate,
        @NotBlank String leaveType,
        String reason
) {}

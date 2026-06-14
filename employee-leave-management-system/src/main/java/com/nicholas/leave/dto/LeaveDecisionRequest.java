package com.nicholas.leave.dto;

import jakarta.validation.constraints.NotBlank;

public record LeaveDecisionRequest(
        @NotBlank String comment
) {}

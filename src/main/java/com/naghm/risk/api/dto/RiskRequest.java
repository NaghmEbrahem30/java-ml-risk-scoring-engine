package com.naghm.risk.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record RiskRequest(
        @NotBlank String transactionId,
        @DecimalMin("0.0") double amount,
        @Min(1) @Max(5000) int latencyMs,
        @DecimalMin("0.0") double deviceTrustScore
) {}

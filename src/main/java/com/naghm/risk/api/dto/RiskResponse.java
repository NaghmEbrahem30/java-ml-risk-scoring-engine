package com.naghm.risk.api.dto;

import java.util.Map;

public record RiskResponse(
        String transactionId,
        double riskScore,
        String decision,
        Map<String, Double> featureContributions
) {}

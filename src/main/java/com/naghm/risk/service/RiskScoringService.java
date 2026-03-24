package com.naghm.risk.service;

import com.naghm.risk.api.dto.RiskRequest;
import com.naghm.risk.api.dto.RiskResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RiskScoringService {
    public RiskResponse score(RiskRequest request) {
        Map<String, Double> features = new HashMap<>();
        double amountFeature = Math.min(request.amount() / 10000.0, 1.0);
        double latencyFeature = Math.min(request.latencyMs() / 1000.0, 1.0);
        double trustPenalty = Math.max(0.0, 1.0 - request.deviceTrustScore());

        features.put("amount_feature", amountFeature);
        features.put("latency_feature", latencyFeature);
        features.put("trust_penalty", trustPenalty);

        double weighted = 0.55 * amountFeature + 0.20 * latencyFeature + 0.25 * trustPenalty;
        double riskScore = Math.round(weighted * 1000.0) / 1000.0;
        String decision = riskScore >= 0.65 ? "BLOCK" : riskScore >= 0.40 ? "REVIEW" : "ALLOW";

        return new RiskResponse(request.transactionId(), riskScore, decision, features);
    }

    public List<RiskResponse> batch(List<RiskRequest> requests) {
        return requests.stream().map(this::score).toList();
    }
}

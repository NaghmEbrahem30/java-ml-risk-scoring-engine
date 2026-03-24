package com.naghm.risk.api;

import com.naghm.risk.api.dto.RiskRequest;
import com.naghm.risk.api.dto.RiskResponse;
import com.naghm.risk.service.RiskScoringService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/risk")
public class RiskController {
    private final RiskScoringService service;

    public RiskController(RiskScoringService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/score")
    public RiskResponse score(@RequestBody @Valid RiskRequest request) {
        return service.score(request);
    }

    @PostMapping("/batch")
    public List<RiskResponse> batch(@RequestBody @Valid List<RiskRequest> requests) {
        return service.batch(requests);
    }
}

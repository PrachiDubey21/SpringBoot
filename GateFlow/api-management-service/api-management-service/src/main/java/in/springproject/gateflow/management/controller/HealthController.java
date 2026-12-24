package in.springproject.gateflow.controller;

import in.springproject.gateflow.dto.responseDto.HealthResponse;
import in.springproject.gateflow.service.HealthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping
    public ResponseEntity<HealthResponse> health() {

        String dbStatus = healthService.getHealth();

        return ResponseEntity.ok(
                new HealthResponse(
                        "API Management Service",
                        "Health check for API Management Service",
                        dbStatus
                )
        );
    }
}
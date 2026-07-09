package com.pricepilot.backend.service;

import com.pricepilot.backend.dto.HealthResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HealthService {

    public HealthResponse getHealthStatus() {

        return new HealthResponse(
                true,
                "PricePilot API is running 🚀",
                LocalDateTime.now()
        );
    }
}
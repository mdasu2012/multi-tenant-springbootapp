package com.example.Multi_Tenancy_SpringbootApp.components;

import org.jspecify.annotations.Nullable;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class PaymentInfoHealthIndicator implements HealthIndicator {

    @Override
    public @Nullable Health health() {
        return Health.up().withDetail("service", "PaymwntDetails").withDetail("status", "Available").build();
    }
}

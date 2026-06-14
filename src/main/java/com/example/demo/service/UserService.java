package com.example.demo.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final Counter requestCounter;

    public UserService(MeterRegistry registry) {
        requestCounter = Counter.builder("demo_requests_total")
                .description("Total demo requests")
                .register(registry);
    }

    public void increment() {
        requestCounter.increment();
    }
}
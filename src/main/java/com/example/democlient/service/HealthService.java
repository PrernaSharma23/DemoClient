package com.example.democlient.service;

import com.example.democlient.repository.GatewayClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class HealthService {
    private static final String VERSION = "1.0.0-client";
    @Autowired
    private GatewayClient gatewayClient;
    private final Instant start = Instant.now();

    public Mono<Map<String, Object>> getHealth() {
        return gatewayClient.get("/health")
                .map(gatewayStatus -> {
                    Map<String, Object> res = new HashMap<>();
                    boolean ok = gatewayStatus.getOrDefault("gateway", "").equals("ok");
                    res.put("service", "client");
                    res.put("status", ok ? "ok" : "degraded");
                    res.put("version", VERSION);
                    res.put("uptime_seconds", java.time.Duration.between(start, Instant.now()).toMillis() / 1000.0);
                    res.put("dependencies", gatewayStatus);
                    return res;
                })
                .onErrorResume(ex -> {
                    Map<String, Object> res = new HashMap<>();
                    res.put("service", "client");
                    res.put("status", "degraded");
                    res.put("version", VERSION);
                    res.put("uptime_seconds", java.time.Duration.between(start, Instant.now()).toMillis() / 1000.0);
                    res.put("dependencies", Map.of("gateway", "unreachable"));
                    return Mono.just(res);
                });
    }
}


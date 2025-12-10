package com.example.democlient.repository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class GatewayClient {
    private final WebClient webClient;

    public GatewayClient() {
        this.webClient = WebClient.builder().baseUrl("http://localhost:8001").build();
    }

    public Mono<Map> get(String path) {
        return webClient.get()
                .uri(path)
                .retrieve()
                .onStatus(status -> status.value() == 404, resp -> Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                .onStatus(status -> status.value() != 200, resp -> Mono.error(new ResponseStatusException(resp.statusCode())))
                .bodyToMono(Map.class)
                .onErrorMap(WebClientResponseException.class, ex -> new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Gateway unreachable", ex));
    }
}

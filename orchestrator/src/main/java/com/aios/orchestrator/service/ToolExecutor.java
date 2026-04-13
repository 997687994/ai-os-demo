package com.aios.orchestrator.service;

import com.aios.orchestrator.model.ToolCall;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class ToolExecutor {
    private final WebClient webClient;
    private final ToolRegistry toolRegistry;

    public ToolExecutor(ToolRegistry toolRegistry) {
        this.webClient = WebClient.create();
        this.toolRegistry = toolRegistry;
    }

    public Mono<Map<String, Object>> executeTool(ToolCall toolCall) {
        String endpoint = toolRegistry.getToolEndpoint(toolCall.getTool());
        if (endpoint == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Tool not found - " + toolCall.getTool());
            return Mono.just(error);
        }

        return webClient.post()
                .uri(endpoint)
                .bodyValue(toolCall.getInput())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .onErrorResume(e -> {
                    Map<String, Object> error = new HashMap<>();
                    error.put("error", "Error executing tool: " + e.getMessage());
                    return Mono.just(error);
                });
    }
}

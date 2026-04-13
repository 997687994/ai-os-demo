package com.aios.orchestrator.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ToolRegistry {
    private final Map<String, String> toolEndpoints = new HashMap<>();

    public ToolRegistry() {
        toolEndpoints.put("web_scraper", "http://localhost:8001/tools/web_scraper");
        toolEndpoints.put("writing_ai", "http://localhost:8001/tools/writing_ai");
        toolEndpoints.put("code_ai", "http://localhost:8001/tools/code_ai");
    }

    public String getToolEndpoint(String toolName) {
        return toolEndpoints.get(toolName);
    }

    public Map<String, String> getAllTools() {
        return new HashMap<>(toolEndpoints);
    }

    public boolean hasTool(String toolName) {
        return toolEndpoints.containsKey(toolName);
    }
}

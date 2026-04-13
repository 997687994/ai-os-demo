package com.aios.orchestrator.model;

import java.util.Map;

public class ChatResponse {
    private Map<String, Object> result;
    private String toolUsed;

    public ChatResponse() {}

    public ChatResponse(Map<String, Object> result, String toolUsed) {
        this.result = result;
        this.toolUsed = toolUsed;
    }

    public Map<String, Object> getResult() {
        return result;
    }

    public void setResult(Map<String, Object> result) {
        this.result = result;
    }

    public String getToolUsed() {
        return toolUsed;
    }

    public void setToolUsed(String toolUsed) {
        this.toolUsed = toolUsed;
    }
}

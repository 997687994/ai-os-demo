package com.aios.orchestrator.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ToolCall {
    @JsonProperty("tool")
    private String tool;
    
    @JsonProperty("input")
    private Object input;

    public ToolCall() {}

    public ToolCall(String tool, Object input) {
        this.tool = tool;
        this.input = input;
    }

    public String getTool() {
        return tool;
    }

    public void setTool(String tool) {
        this.tool = tool;
    }

    public Object getInput() {
        return input;
    }

    public void setInput(Object input) {
        this.input = input;
    }
}

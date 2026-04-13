package com.aios.orchestrator.controller;

import com.aios.orchestrator.model.ChatRequest;
import com.aios.orchestrator.model.ChatResponse;
import com.aios.orchestrator.model.ToolCall;
import com.aios.orchestrator.service.LLMService;
import com.aios.orchestrator.service.ToolExecutor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/chat")
public class ChatController {
    private final LLMService llmService;
    private final ToolExecutor toolExecutor;

    public ChatController(LLMService llmService, ToolExecutor toolExecutor) {
        this.llmService = llmService;
        this.toolExecutor = toolExecutor;
    }

    @PostMapping
    public Mono<ChatResponse> chat(@RequestBody ChatRequest request) {
        ToolCall toolCall = llmService.generateToolCall(request.getMessage());
        return toolExecutor.executeTool(toolCall)
                .map(result -> new ChatResponse(result, toolCall.getTool()));
    }
}

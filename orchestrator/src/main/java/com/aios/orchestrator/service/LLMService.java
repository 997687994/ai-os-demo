package com.aios.orchestrator.service;

import com.aios.orchestrator.model.ToolCall;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LLMService {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ToolCall generateToolCall(String userMessage) {
        if (userMessage.contains("http://") || userMessage.contains("https://")) {
            Map<String, Object> input = new HashMap<>();
            input.put("url", extractUrl(userMessage));
            input.put("mode", "fast");
            return new ToolCall("web_scraper", input);
        }
        
        String lowerMessage = userMessage.toLowerCase();
        
        if (lowerMessage.contains("scrape") || lowerMessage.contains("url") || lowerMessage.contains("website") 
                || lowerMessage.contains("网页") || lowerMessage.contains("爬取") || lowerMessage.contains("分析")) {
            Map<String, Object> input = new HashMap<>();
            input.put("url", extractUrl(userMessage));
            input.put("mode", "fast");
            return new ToolCall("web_scraper", input);
        } else if (lowerMessage.contains("code") || lowerMessage.contains("program") || lowerMessage.contains("function")
                || lowerMessage.contains("代码") || lowerMessage.contains("程序")) {
            Map<String, Object> input = new HashMap<>();
            input.put("requirement", userMessage);
            return new ToolCall("code_ai", input);
        } else if (lowerMessage.contains("write") || lowerMessage.contains("article") || lowerMessage.contains("essay")
                || lowerMessage.contains("写") || lowerMessage.contains("文章")) {
            Map<String, Object> input = new HashMap<>();
            input.put("topic", extractTopic(userMessage));
            input.put("style", "professional");
            return new ToolCall("writing_ai", input);
        }
        
        Map<String, Object> defaultInput = new HashMap<>();
        defaultInput.put("topic", userMessage);
        defaultInput.put("style", "friendly");
        return new ToolCall("writing_ai", defaultInput);
    }

    private String extractUrl(String message) {
        String[] words = message.split("\\s+");
        for (String word : words) {
            if (word.startsWith("http://") || word.startsWith("https://")) {
                return word;
            }
        }
        return "https://example.com";
    }

    private String extractTopic(String message) {
        return message.replaceAll("(?i)write.*about|article.*about|essay.*about", "").trim();
    }
}

package com.yanhuan.ai.langchain4j.controller;

import com.yanhuan.ai.langchain4j.service.McpAssistant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Flux;

@Slf4j
@RequestMapping("/mcp")
public class McpController {

    @Resource
    private McpAssistant mcpAssistant;

    @GetMapping("/chat")
    public Flux<String> mcpChat(@RequestParam(name = "question",required = false) String question) {
        return mcpAssistant.chat(question);
    }
}

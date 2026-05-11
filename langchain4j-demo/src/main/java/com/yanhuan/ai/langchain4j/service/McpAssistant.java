package com.yanhuan.ai.langchain4j.service;

import reactor.core.publisher.Flux;

public interface McpAssistant {

    Flux<String> chat(String question);
}

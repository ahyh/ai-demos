package com.yanhuan.ai.langchain4j.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

public interface ChatMemoryService {

    String chatWithMemory(@MemoryId String userId, @UserMessage String prompt);
}

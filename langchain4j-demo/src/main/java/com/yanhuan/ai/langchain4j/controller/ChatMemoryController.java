package com.yanhuan.ai.langchain4j.controller;

import com.yanhuan.ai.langchain4j.service.ChatMemoryService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/memory/chat")
public class ChatMemoryController {

    @Resource
    private ChatMemoryService deepseekChatMemory;

    @GetMapping
    public String memroryChat() {
        deepseekChatMemory.chatWithMemory("1", "hello, my name is Harvey");
        String answer1 = deepseekChatMemory.chatWithMemory("1", "What is my name");
        log.info("answer1 {}", answer1);

        deepseekChatMemory.chatWithMemory("2", "hello, my name is QQ");
        String answer2 = deepseekChatMemory.chatWithMemory("2", "What is my name");
        log.info("answer2 {}", answer2);

        return answer1 + answer2;
    }
}

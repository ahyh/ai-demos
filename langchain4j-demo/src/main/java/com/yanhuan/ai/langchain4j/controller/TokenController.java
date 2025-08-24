package com.yanhuan.ai.langchain4j.controller;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/token")
public class TokenController {

    @Resource(name = "deepseek")
    private ChatModel deepseek;

    @GetMapping("/deepseek")
    public String deepseekChat(@RequestParam(name = "q", required = false, defaultValue = "who are you?") String question) {
        ChatResponse chatResponse = deepseek.chat(UserMessage.from(question));
        System.out.println(chatResponse.tokenUsage().inputTokenCount());
        System.out.println(chatResponse.tokenUsage().outputTokenCount());
        System.out.println(chatResponse.tokenUsage().totalTokenCount());
        return chatResponse.aiMessage().text();
    }
}

package com.yanhuan.ai.langchain4j.controller;

import com.yanhuan.ai.langchain4j.prompt.LawPrompt;
import com.yanhuan.ai.langchain4j.service.LawChatAssistant;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/law/chat")
public class LawChatController {

    @Resource
    private LawChatAssistant lawChatAssistant;

    @GetMapping
    public String lawChat() {
        String json = lawChatAssistant.chat("什么是知识产权?", 2000, "json");
        return json;
    }

    @GetMapping("/prompt")
    public String lawChat2() {
        LawPrompt lawPrompt = new LawPrompt();
        lawPrompt.setLegal("知识产权");
        lawPrompt.setFormat("json");
        lawPrompt.setQuestion("专利有哪些类型，每种类型的审核时间多长？");
        lawPrompt.setWordLimit(2000);
        String json = lawChatAssistant.chat(lawPrompt);
        return json;
    }

    @GetMapping("/response")
    public String lawChatResponse() {
        ChatResponse response = lawChatAssistant.chatResponse("介绍一下婚姻法对女性的权益保障?", 2000, "json");
        return response.aiMessage().text();
    }
}

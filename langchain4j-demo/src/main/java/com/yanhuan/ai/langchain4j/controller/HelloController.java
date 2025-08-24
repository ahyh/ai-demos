package com.yanhuan.ai.langchain4j.controller;

import dev.langchain4j.model.chat.ChatModel;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/chat")
public class HelloController {

    @Resource(name = "deepseek")
    private ChatModel deepseek;

    @Resource(name = "qwen")
    private ChatModel qwen;

    @GetMapping("/deepseek")
    public String deepseekChat(@RequestParam(name = "q", required = false, defaultValue = "who are you?") String question) {
        return deepseek.chat(question);
    }

    @GetMapping("/qwen")
    public String qwenChat(@RequestParam(name = "q",  required = false, defaultValue = "who are you?") String question) {
        return qwen.chat(question);
    }

}

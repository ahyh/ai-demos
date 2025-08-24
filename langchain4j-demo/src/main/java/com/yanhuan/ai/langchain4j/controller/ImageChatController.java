package com.yanhuan.ai.langchain4j.controller;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.RestController;

import java.util.Base64;

/**
 * 理解图片中的内容
 */
@RestController
@RequestMapping("/image/chat")
public class ImageChatController {

    @jakarta.annotation.Resource(name = "qwen")
    private ChatModel qwen;

    @Value("classpath:static/images/test.png")
    private Resource resource;

    @GetMapping
    public String imageChat() throws Exception {
        String result = null;

        /**
         * 将图片base64编码
         */
        byte[] contentAsByteArray = resource.getContentAsByteArray();
        String base64Data = Base64.getEncoder().encodeToString(contentAsByteArray);

        /**
         * 构造text content和image content
         */
        UserMessage userMessage = UserMessage.from(TextContent.from("从下面这张图片判断编程使用的语言并给出理由"),
                ImageContent.from(base64Data, "image/png"));

        ChatResponse chatResponse = qwen.chat(userMessage);
        result = chatResponse.aiMessage().text();

        TokenUsage tokenUsage = chatResponse.tokenUsage();
        System.out.println(tokenUsage.inputTokenCount());
        System.out.println(tokenUsage.outputTokenCount());
        System.out.println(tokenUsage.totalTokenCount());

        return result;
    }
}

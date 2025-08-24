package com.yanhuan.ai.llm;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
public class ChatController {

    @Qualifier("openAiChatModel")
    @Resource
    private ChatModel chatModel;

//    @Resource
//    private ChatClient chatClient;

    @GetMapping("/hello-ai")
    public String hello(@RequestParam(value = "message", defaultValue = "hello") String message) {
        String call = chatModel.call(message);
        log.info(call);
        return call;
    }

    @GetMapping("/prompt")
    public String prompt(@RequestParam(value = "message", defaultValue = "hello") String message) {
        Prompt prompt = new Prompt(message, ChatOptions.builder().temperature(0.9).build());
        ChatResponse chatResponse = chatModel.call(prompt);
        return chatResponse.getResult().getOutput().getText();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "who are you?") String message) {
        String content = ChatClient.builder(chatModel).build().prompt()   // 提示词
                .user(message) // 用户输入信息
                .call()  // 请求大模型
                .content();  // 返回文本
        log.info(content);
        return content;
    }

    @GetMapping("/chatai")
    public String chatai(@RequestParam(value = "message", defaultValue = "who are you?") String message) {
        String content = ChatClient.builder(chatModel).build().prompt().user(message).call().content();
        return content;
    }

    /**
     * 使用流式响应
     */
    @GetMapping(value = "/chat/stream", produces = "text/html;charset=UTF-8")
    public Flux<String> chatStream(@RequestParam(value = "message", defaultValue = "你是谁？") String message) {
        Flux<String> content = ChatClient.builder(chatModel).build().prompt().user(message).stream().content();
        return content;
    }

}

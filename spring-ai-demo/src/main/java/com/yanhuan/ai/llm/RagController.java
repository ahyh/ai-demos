package com.yanhuan.ai.llm;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(value = "/rag")
public class RagController {

    @Resource
    private ChatClient javaChatClient;

    @Resource
    private VectorStore vectorStore;

    @GetMapping("/test")
    public String rag(@RequestParam(value = "msg", defaultValue = "what is java") String msg) {
        String content = javaChatClient.prompt()
                .user(msg)
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .call().content();

        return content;
    }
}

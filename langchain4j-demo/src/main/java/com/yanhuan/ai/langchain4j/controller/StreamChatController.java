package com.yanhuan.ai.langchain4j.controller;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * 流式输出
 */
@Slf4j
@RestController
@RequestMapping("/stream/chat")
public class StreamChatController {

    @Resource(name = "deepseekStream")
    private StreamingChatModel deepseekStream;

    @Resource(name = "qwenStream")
    private StreamingChatModel qwenStream;

    @GetMapping("/deepseek/v1")
    public Flux<String> getResultFlux(@RequestParam(name = "q", defaultValue = "who are you?", required = false) String question) {
        return Flux.create(emitter-> deepseekStream.chat(question, new StreamingChatResponseHandler() {
            @Override
            public void onPartialResponse(String s) {
                emitter.next(s);
            }

            @Override
            public void onCompleteResponse(ChatResponse chatResponse) {
                emitter.complete();
            }

            @Override
            public void onError(Throwable throwable) {
                emitter.error(throwable);
            }
        }));
    }

    /**
     * 前端交互直接结束
     */
    @GetMapping("/deepseek/v2")
    public void getResult(@RequestParam(name = "q", defaultValue = "who are you?", required = false) String question,
                          HttpServletRequest request, HttpServletResponse response) {
        deepseekStream.chat(question, new StreamingChatResponseHandler() {
            @Override
            public void onPartialResponse(String s) {
                log.info(s);
            }

            @Override
            public void onCompleteResponse(ChatResponse chatResponse) {
                try {
                    log.info("input token {}", chatResponse.tokenUsage().inputTokenCount());
                    log.info("output token {}", chatResponse.tokenUsage().inputTokenCount());
                    log.info("total token {}", chatResponse.tokenUsage().inputTokenCount());
                } catch (Exception e) {
                    log.error(e.getMessage());
                }
            }

            @Override
            public void onError(Throwable throwable) {
                log.error("error: ", throwable);
            }
        });
    }
}

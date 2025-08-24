package com.yanhuan.ai.llm;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class FunctionController {

//    @Resource
//    private ChatClient chatClient;

    @Qualifier("openAiChatModel")
    @Resource
    private ChatModel chatModel;

    @GetMapping(value = "/func", produces = MediaType.APPLICATION_STREAM_JSON_VALUE)
    public String func(@RequestParam("msg") String msg) {

        String content = ChatClient.builder(chatModel)
                .build().prompt()
                .system("""
                        你是算术运算器的代理。
                        你能够支持整数的加法运算和乘法运算，其余运算暂不支持，如果用户的问题不支持请告知详情。
                        在提供加法运算和乘法运算操作之前，你必须从用户处获取如下信息：两个整数，运算类型。
                        请调用自定义函数执行加法运算、乘法运算。
                        请讲中文。
                        """)
                .user(msg)
                .tools(new CalTools())
                .call()
                .content();

        return content;
    }
}

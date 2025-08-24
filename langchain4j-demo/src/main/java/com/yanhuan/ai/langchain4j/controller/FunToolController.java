package com.yanhuan.ai.langchain4j.controller;

import com.yanhuan.ai.langchain4j.service.FunctionAssistant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/tool")
public class FunToolController {

    @Resource
    private FunctionAssistant functionAssistant;

    @GetMapping
    public String tool() {
        String chat = functionAssistant.chat("开张发票，公司：**科技有限公司，税号：123456，金额：500.67");
        return "success" + chat;
    }

    @GetMapping("/add")
    public String toolAdd() {
        String chat = functionAssistant.chat("请计算9的开方是多少？");
        return "success" + chat;
    }
}

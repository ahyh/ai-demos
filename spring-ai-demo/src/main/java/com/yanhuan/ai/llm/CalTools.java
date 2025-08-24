package com.yanhuan.ai.llm;

import org.springframework.ai.tool.annotation.Tool;

public class CalTools {

    @Tool(description = "加法运算")
    public int addOperation(int a, int b) {
        return a + b;
    }

    @Tool(description = "乘法运算")
    public int mulOperation(int a, int b) {
        return a * b;
    }
}

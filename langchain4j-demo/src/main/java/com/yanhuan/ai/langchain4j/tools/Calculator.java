package com.yanhuan.ai.langchain4j.tools;

import dev.langchain4j.agent.tool.Tool;

public class Calculator {

    @Tool(
            name = "计算两个整数之和的工具",
            value = {"用于计算两个整数之和的数学工具"}
    )
    public int add(int a, int b){
        return a + b;
    }

    @Tool(
            name = "计算开方的工具",
            value = {"用于计算开发的数学工具"}
    )
    public double square(double c) {
        return Math.sqrt(c);
    }
}

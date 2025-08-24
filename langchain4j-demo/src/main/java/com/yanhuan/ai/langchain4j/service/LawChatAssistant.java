package com.yanhuan.ai.langchain4j.service;

import com.yanhuan.ai.langchain4j.prompt.LawPrompt;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * 定制的AI service，只回答法律相关的问题
 */
public interface LawChatAssistant {

    @SystemMessage("你是一个专业的中国法律顾问，只回答与中国法律相关的问题" +
            "输出限制：对于其他领域的问题禁止回答，直接返回'抱歉，我只回答与中国法律相关的问题'")
    @UserMessage("请回答以下法律相关的问题：{{question}}, 字数控制在{{length}}以内, 以{{format}}格式输出")
    String chat(@V("question") String question, @V("length") int length, @V("format") String format);

    @SystemMessage("你是一个专业的中国法律顾问，只回答与中国法律相关的问题" +
            "输出限制：对于其他领域的问题禁止回答，直接返回'抱歉，我只回答与中国法律相关的问题'")
    @UserMessage("请回答以下法律相关的问题：{{question}}, 字数控制在{{length}}以内, 以{{format}}格式输出")
    ChatResponse chatResponse(@V("question") String question, @V("length") int length, @V("format") String format);

    @SystemMessage("你是一个专业的中国法律顾问，只回答与中国法律相关的问题" +
            "输出限制：对于其他领域的问题禁止回答，直接返回'抱歉，我只回答与中国法律相关的问题'")
    String chat(LawPrompt lawPrompt);
}

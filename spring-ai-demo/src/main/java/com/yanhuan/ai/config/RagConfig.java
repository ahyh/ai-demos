package com.yanhuan.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Configuration
public class RagConfig {

    @Bean
    public ChatClient javeChatClient(OpenAiChatModel openAiChatModel) {
        return ChatClient.builder(openAiChatModel).defaultSystem("你将作为一名Java高级开发工程师，对于用户的使用需求做出回答")
                .build();
    }

    @Bean
    public VectorStore vectorStore(OpenAiEmbeddingModel embeddingModel) {
        SimpleVectorStore simpleVectorStore = SimpleVectorStore.builder(embeddingModel).build();
        // 生成一个doc，并向量化存储
        List<Document> documents = List.of(new Document("""
                产品说明：
                名称：Java开发语言
                描述：Java是一种面向对象的开发语言
                特性：
                    1- 封装
                    2- 继承
                    3- 多态
                """));

        simpleVectorStore.add(documents);
        return simpleVectorStore;
    }
}

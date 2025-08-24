package com.yanhuan.ai.langchain4j.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "llm.config")
public class LLMProperties {

    private String apiKey;

    private String baseUrl;

    private String deepseekChatModel;

    private String qwenChatModel;

    private String embeddingModel;

    private String embeddingBaseUrl;

}

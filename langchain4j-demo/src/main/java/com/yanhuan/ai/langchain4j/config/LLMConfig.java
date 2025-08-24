package com.yanhuan.ai.langchain4j.config;

import com.yanhuan.ai.langchain4j.service.*;
import com.yanhuan.ai.langchain4j.tools.Calculator;
import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.agent.tool.ToolSpecifications;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import dev.langchain4j.mcp.client.transport.stdio.StdioMcpTransport;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.memory.chat.TokenWindowChatMemory;
import dev.langchain4j.model.TokenCountEstimator;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.request.json.JsonObjectSchema;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.model.openai.OpenAiTokenCountEstimator;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.tool.ToolExecutor;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.mcp.client.*;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * 配置两个不同的LLM
 */
@Configuration
public class LLMConfig {

    @Resource
    private LLMProperties llmProperties;

    @Bean("deepseek")
    public ChatModel deepseekChatModel() {
        return OpenAiChatModel.builder()
                .apiKey(llmProperties.getApiKey())
                .modelName(llmProperties.getDeepseekChatModel())
                .baseUrl(llmProperties.getBaseUrl())
                .timeout(Duration.ofSeconds(120L))
                .build();
    }


    @Bean("qwen")
    public ChatModel qwenChatModel() {
        return OpenAiChatModel.builder()
                .apiKey(llmProperties.getApiKey())
                .modelName(llmProperties.getQwenChatModel())
                .baseUrl(llmProperties.getBaseUrl())
                .build();
    }

    @Bean("deepseekStream")
    public StreamingChatModel deepseekStreamChatModel() {
        return OpenAiStreamingChatModel.builder()
                .apiKey(llmProperties.getApiKey())
                .modelName(llmProperties.getDeepseekChatModel())
                .baseUrl(llmProperties.getBaseUrl())
                .timeout(Duration.ofSeconds(300L))
                .build();
    }


    @Bean("qwenStream")
    public StreamingChatModel qwenStreamChatModel() {
        return OpenAiStreamingChatModel.builder()
                .apiKey(llmProperties.getApiKey())
                .modelName(llmProperties.getQwenChatModel())
                .baseUrl(llmProperties.getBaseUrl())
                .build();
    }

    /**
     * 带message history的chatModel
     */
    @Bean("deepseekChatMemory")
    public ChatMemoryService deepseekChatMemory(ChatModel deepseek) {
        return AiServices.builder(ChatMemoryService.class)
                .chatModel(deepseek)
                // 基于消息的个数
//                .chatMemoryProvider(id -> MessageWindowChatMemory.withMaxMessages(100))

                // 基于token的数量
                .chatMemoryProvider(id -> TokenWindowChatMemory.withMaxTokens(10000, new OpenAiTokenCountEstimator("gpt-4")))
                .build();

    }

    @Bean("deepseekLawAssistant")
    public LawChatAssistant deepseekLawAssistant(ChatModel deepseek) {
        return AiServices.builder(LawChatAssistant.class)
                .chatModel(deepseek)
                // 基于消息的个数
//                .chatMemoryProvider(id -> MessageWindowChatMemory.withMaxMessages(100))

                // 基于token的数量
                .chatMemoryProvider(id -> TokenWindowChatMemory.withMaxTokens(10000, new OpenAiTokenCountEstimator("gpt-4")))
                .build();

    }

    /**
     * 带function tool的LLM service
     */
    @Bean("deepseekFuncTool")
    public FunctionAssistant functionAssistant(ChatModel deepseek) {
        ToolSpecification toolSpecification = ToolSpecification.builder()
                .name("开具发票助手")
                .description("根据用户提供的开票信息，开具发票")
                .parameters(JsonObjectSchema.builder()
                        .addStringProperty("companyName", "公司名称")
                        .addStringProperty("dutyNumber", "税号序列")
                        .addStringProperty("amount", "开票金额，保留两位有效数字")
                        .build())
                .build();

        // 业务逻辑
        ToolExecutor toolExecutor = (toolExecutionRequest, memoryId) -> {
            System.out.println(toolExecutionRequest.id());
            System.out.println(toolExecutionRequest.name());
            System.out.println(toolExecutionRequest.arguments());
            return "开具成功";
        };

        return AiServices.builder(FunctionAssistant.class)
                .chatModel(deepseek)
                .tools(Map.of(toolSpecification, toolExecutor))
                .tools(new Calculator())
                .chatMemoryProvider(id -> TokenWindowChatMemory.withMaxTokens(10000, new OpenAiTokenCountEstimator("gpt-4")))
                .build();
    }


    @Bean
    public EmbeddingModel embeddingModel() {
        return OpenAiEmbeddingModel.builder()
                .apiKey(llmProperties.getApiKey())
                .modelName(llmProperties.getEmbeddingModel())
                .baseUrl(llmProperties.getEmbeddingBaseUrl())
                .timeout(Duration.ofSeconds(360L))
                .build();
    }

    /**
     * 使用本地内存的方式，生产环境推荐使用专业的向量数据库
     */
    @Bean
    public EmbeddingStore<TextSegment> embeddingStore(EmbeddingModel embeddingModel) {
        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
        return embeddingStore;
    }

    /**
     * 创建RagChatAssistant实例
     */
    @Bean("ragChatAssistant")
    public RagChatAssistant ragChatAssistant(ChatModel deepseek, EmbeddingStore<TextSegment> embeddingStore) {
        return AiServices.builder(RagChatAssistant.class)
                .chatModel(deepseek)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(EmbeddingStoreContentRetriever.from(embeddingStore))
                .build();
    }

    @Bean("mcpAssistant")
    public McpAssistant mcpAssistant(StreamingChatModel deepseekStream) {

        McpTransport mcpTransport = new HttpMcpTransport.Builder()
                .sseUrl("http://localhost:8080/sse")
                .build();
        McpClient mcpClient = new DefaultMcpClient.Builder().transport(mcpTransport).initializationTimeout(Duration.ofSeconds(60L))
                .promptsTimeout(Duration.ofSeconds(300L)).toolExecutionTimeout(Duration.ofSeconds(300L)).build();
        McpToolProvider toolProvider = McpToolProvider.builder().mcpClients(mcpClient).build();
        return AiServices.builder(McpAssistant.class)
                .streamingChatModel(deepseekStream)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .toolProvider(toolProvider)
                .build();
    }
}

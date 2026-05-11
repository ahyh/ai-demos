package com.yanhuan.ai.langchain4j.controller;

import com.yanhuan.ai.langchain4j.service.McpAssistant;
import com.yanhuan.ai.langchain4j.service.RagChatAssistant;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.IngestionResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Flux;

import java.io.FileInputStream;

@Slf4j
@RequestMapping("/rag")
public class RagController {

    @Resource
    private RagChatAssistant ragChatAssistant;

    @Resource
    private EmbeddingStore embeddingStore;

    @GetMapping("/add")
    public String add() throws Exception {
        FileInputStream stream = new FileInputStream("E:\\BaiduNetdiskDownload\\alibaba-java.docx");

        Document document = new ApacheTikaDocumentParser().parse(stream);

        IngestionResult result = EmbeddingStoreIngestor.ingest(document, embeddingStore);

        String chat = ragChatAssistant.chat("错误码00000和A0001分别是什么？");

        System.out.println(chat);
        return chat;
    }
}

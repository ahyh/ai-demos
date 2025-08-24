package com.yanhuan.ai.langchain4j.controller;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static dev.langchain4j.store.embedding.filter.MetadataFilterBuilder.metadataKey;

@Slf4j
@RequestMapping("/embedding")
@RestController
public class EmbeddingController {

    @Resource
    private EmbeddingModel embeddingModel;

    @Resource
    private EmbeddingStore<TextSegment> embeddingStore;


    @GetMapping("/embed")
    public String embed() {
        String prompt = """
                草
            离离原上草，
            一岁一枯荣。
            野火烧不尽，
            春风吹又生。
            """;
        Response<Embedding> embeddingResponse = embeddingModel.embed(prompt);
        log.info("embeddingResponse: {}", embeddingResponse);
        return embeddingResponse.content().toString();
    }

    /**
     * 向embedding数据库中写入记录
     */
    @GetMapping("/add")
    public String add() {
        String prompt = "离离原上草,一岁一枯荣";
        TextSegment segment = TextSegment.from(prompt);
        segment.metadata().put("id", "123456");
        Embedding embedding = embeddingModel.embed(segment).content();
        String result = embeddingStore.add(embedding, segment);
        log.info("add segment to embedding store: {}", result);
        return result;
    }

    @GetMapping("/query")
    public String query() {
        String prompt = """
                草
            离离原上草，
            一岁一枯荣。
            野火烧不尽，
            春风吹又生。
            """;
        TextSegment segment = TextSegment.from(prompt);
        segment.metadata().put("id", "123456");
        Embedding embedding = embeddingModel.embed(segment).content();
        String result = embeddingStore.add(embedding, segment);

        EmbeddingSearchRequest request = EmbeddingSearchRequest.builder().queryEmbedding(embeddingModel.embed("草说的是什么").content()).maxResults(1).build();

        EmbeddingSearchResult<TextSegment> search = embeddingStore.search(request);
        System.out.println(search);

        return "success";
    }

    @GetMapping("/query2")
    public String query2() {
        String prompt = """
            产品说明：
                名称：Java开发语言
                描述：Java是一种面向对象的开发语言
                特性：
                    1- 封装
                    2- 继承
                    3- 多态
            """;
        TextSegment segment = TextSegment.from(prompt);
        segment.metadata().put("id", "1234567");
        Embedding embedding = embeddingModel.embed(segment).content();
        String result = embeddingStore.add(embedding, segment);

        EmbeddingSearchRequest request = EmbeddingSearchRequest.builder()
                .queryEmbedding(embeddingModel.embed("Java开发语言的特性").content())
                .filter(metadataKey("id").isEqualTo("1234567"))
                .maxResults(1).build();

        EmbeddingSearchResult<TextSegment> search = embeddingStore.search(request);
        System.out.println(search);

        return "success";
    }

}

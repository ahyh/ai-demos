package com.yanhuan.ai.ollama;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(value = "/ollama")
public class OllamaController {

    @Qualifier("ollamaChatModel")
    @Resource
    private OllamaChatModel ollamaChatModel;

    @GetMapping(value = "/test",  produces = MediaType.APPLICATION_STREAM_JSON_VALUE)
    public String ollama(@RequestParam(value = "msg", defaultValue = "hello") String msg) {
        String result = ollamaChatModel.call(msg);
        log.info(result);
        return result;
    }
}

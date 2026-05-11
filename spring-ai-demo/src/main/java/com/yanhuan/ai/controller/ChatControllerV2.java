package com.yanhuan.ai.controller;

import com.yanhuan.ai.dto.ChatDto;
import com.yanhuan.ai.dto.ChatEventVO;
import com.yanhuan.ai.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@Slf4j
@RequestMapping("/chatv2")
@RestController
@RequiredArgsConstructor
@ConditionalOnProperty(name = "enable.chat.client", havingValue = "true")
public class ChatControllerV2 {

    private final ChatService chatService;

    @GetMapping(produces = "text/event-stream;charset=UTF-8" )
    public Flux<ChatEventVO> chat(@RequestParam (name = "q",defaultValue = "你是谁?",required = false) String question,
                                  @RequestParam (name = "s",defaultValue = "huan",required = false) String sessionId) {
        return chatService.chat(question, sessionId);
    }


}

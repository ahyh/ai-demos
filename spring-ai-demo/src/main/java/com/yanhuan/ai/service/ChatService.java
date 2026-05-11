package com.yanhuan.ai.service;

import com.yanhuan.ai.dto.ChatEventVO;
import reactor.core.publisher.Flux;

public interface ChatService {

    Flux<ChatEventVO> chat(String question, String sessionId);

    void stop(String sessionId);
}

package com.yanhuan.ai.controller;

import com.yanhuan.ai.pojo.MessageVo;
import com.yanhuan.ai.pojo.SessionVo;
import com.yanhuan.ai.service.ChatSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/session")
@RequiredArgsConstructor
public class ChatSessionController {


    private final ChatSessionService chatSessionService;

    /**
     * 新建会话
     */
    @PostMapping
    public SessionVo createSession(@RequestParam(value = "n", defaultValue = "3", required = false) Integer num) {
        return this.chatSessionService.createSession(num);
    }

    /**
     * 新建会话
     */
    @GetMapping("/hot")
    public List<SessionVo.Example> hotExamples(@RequestParam(value = "n", defaultValue = "3", required = false) Integer num) {
        return this.chatSessionService.hotExamples(num);
    }

    @GetMapping("/{sessionId}")
    public List<MessageVo> queryBySessionId(@PathVariable("sessionId") String sessionId) {
        return this.chatSessionService.queryBySessionId(sessionId);
    }

}

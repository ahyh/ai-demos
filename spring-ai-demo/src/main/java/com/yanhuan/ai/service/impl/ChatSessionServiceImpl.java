package com.yanhuan.ai.service.impl;

import cn.hutool.core.stream.StreamUtil;
import com.google.common.collect.Lists;
import com.yanhuan.ai.enums.MessageTypeEnum;
import com.yanhuan.ai.mapper.ChatSessionMapper;
import com.yanhuan.ai.pojo.ChatSession;
import com.yanhuan.ai.pojo.MessageVo;
import com.yanhuan.ai.pojo.SessionVo;
import com.yanhuan.ai.properties.SessionProperties;
import com.yanhuan.ai.service.ChatSessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatSessionServiceImpl implements ChatSessionService {

    private final SessionProperties sessionProperties;
    private final ChatSessionMapper chatSessionMapper;
    private final ChatMemory chatMemory;

    @Override
    public SessionVo createSession(Integer num) {
        SessionVo sessionVo = new SessionVo();
        sessionVo.setTitle(sessionProperties.getTitle());
        sessionVo.setDescribe(sessionProperties.getDescribe());

        sessionVo.setExamples(Lists.newArrayList(sessionProperties.getExamples().get(0), sessionProperties.getExamples().get(1), sessionProperties.getExamples().get(2)));
        sessionVo.setSessionId(UUID.randomUUID().toString());

        ChatSession session = ChatSession.builder().title(sessionVo.getTitle())
                .creater(10000L).updater(10000L)
                .sessionId(sessionVo.getSessionId()).userId(10000L).build();
        boolean insert = chatSessionMapper.insert(session);
        log.info("insert chat session: {}", insert);
        return sessionVo;
    }

    @Override
    public List<SessionVo.Example> hotExamples(Integer num) {
        Random random = new Random();
        Set<Integer> set = new HashSet<>();
        do {
            set.add(random.nextInt(sessionProperties.getExamples().size()));
        } while (set.size() != num);
        List<SessionVo.Example> list = new ArrayList<>();
        for (Integer index:set) {
            list.add(sessionProperties.getExamples().get(index));
        }
        return list;
    }

    @Override
    public List<MessageVo> queryBySessionId(String sessionId) {
        // 根据会话ID获取对话ID
        String conversationId = "userId:" + sessionId;
        // 从Redis中获取历史消息
        List<Message> messageList = this.chatMemory.get(conversationId);
        // 过滤并转换消息列表
        return StreamUtil.of(messageList)
                // 过滤掉非用户消息和助手消息
                .filter(message -> message.getMessageType() == MessageType.ASSISTANT || message.getMessageType() == MessageType.USER)
                // 转换为MessageVO对象
                .map(message -> MessageVo.builder()
                        .content(message.getText())
                        .type(MessageTypeEnum.valueOf(message.getMessageType().name()))
                        .build())
                .toList();
    }
}

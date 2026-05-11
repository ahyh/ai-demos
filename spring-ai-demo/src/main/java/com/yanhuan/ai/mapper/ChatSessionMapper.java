package com.yanhuan.ai.mapper;

import com.yanhuan.ai.pojo.ChatSession;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatSessionMapper {

    ChatSession getChatSessionById(Long id);

    boolean insert(ChatSession chatSession);
}

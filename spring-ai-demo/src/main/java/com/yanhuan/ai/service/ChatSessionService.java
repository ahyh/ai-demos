package com.yanhuan.ai.service;

import com.yanhuan.ai.pojo.MessageVo;
import com.yanhuan.ai.pojo.SessionVo;

import java.util.List;

public interface ChatSessionService {

    /**
     * 创建会话session
     *
     * @param num 热门问题的数量
     * @return 会话信息
     */
    SessionVo createSession(Integer num);

    List<SessionVo.Example> hotExamples(Integer num);

    /**
     * 根据会话id查询消息列表
     *
     * @param sessionId 会话id
     * @return 消息列表
     */
    List<MessageVo> queryBySessionId(String sessionId);
}

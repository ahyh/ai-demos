package com.yanhuan.ai.service.impl;

import cn.hutool.core.util.IdUtil;
import com.yanhuan.ai.constants.PromptConstants;
import com.yanhuan.ai.dto.ChatEventVO;
import com.yanhuan.ai.enums.ChatEventTypeEnum;
import com.yanhuan.ai.service.ChatService;
import com.yanhuan.ai.tools.ToolResultHolder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "enable.chat.client", havingValue = "true")
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    private static final Map<String, Boolean> GENERATE_MAP = new ConcurrentHashMap<>();
    /**
     * LLM chat
     */
    @Override
    public Flux<ChatEventVO> chat(String question, String sessionId) {
        // 大模型输出内容的缓存器，用于在输出中断后的数据存储
        StringBuilder outputBuilder = new StringBuilder();

        // 生成requestId
        String requestId = IdUtil.simpleUUID();
        return this.chatClient.prompt()
                .system(promptSystem -> promptSystem
                        .text(PromptConstants.SYSTEM_PROMPT1)
                        .params(Map.of("now",  DateFormatUtils.format(new Date(), "yyyy-MM-dd HH:mm:ss")))
                )
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, "userId:" + sessionId))   // 模拟userId+sessionId
                .toolContext(Map.of("requestId", requestId))   // 向Tool传递参数
                .user(question)
                .stream()
                .chatResponse()
                .doFirst(() -> GENERATE_MAP.put(sessionId, true))
                .doOnComplete(() -> GENERATE_MAP.remove(sessionId))   // 正常结束的时候删除标记
                .doOnError(throwable -> GENERATE_MAP.remove(sessionId))     // 异常结束的时候删除标记
                .doOnCancel(()-> this.saveStopHistoryRecord("userId:" + sessionId, outputBuilder.toString()))   // 当输出被取消时，保存输出的内容到历史记录中
                .takeWhile(chatResponse -> GENERATE_MAP.getOrDefault(sessionId, false))   // doOnCancel一定要放在takeWhile上面，否则doOnCancel不生效。
                .filter(chatResponse -> StringUtils.isNoneBlank(chatResponse.getResult().getOutput().getText()))
                .map(chatResponse -> {
                    // 获取大模型的输出的内容
                    String text = chatResponse.getResult().getOutput().getText();
                    // 追加到输出内容中
                    outputBuilder.append(text);
                    // 封装响应对象
                    return ChatEventVO.builder()
                            .eventData(text)
                            .eventType(ChatEventTypeEnum.DATA.getValue())
                            .build();
                })
                .concatWith(Flux.defer(()->{
                    Map<String, Object> map = ToolResultHolder.get(requestId);
                    if (MapUtils.isNotEmpty(map)) {
                        ToolResultHolder.remove(requestId);  // 清理掉容器中的tools返回数据
                        return Flux.just(ChatEventVO.builder()
                                .eventType(ChatEventTypeEnum.PARAM.getValue())
                                .eventData(map).build(),
                                ChatEventVO.builder()
                                        .eventType(ChatEventTypeEnum.STOP.getValue())
                                        .build()

                        );
                    }
                    return Flux.just(ChatEventVO.builder()  // 标记输出结束
                            .eventType(ChatEventTypeEnum.STOP.getValue())
                            .build());
                }))
                .concatWith(Flux.just(ChatEventVO.builder()  // 标记输出结束
                        .eventType(ChatEventTypeEnum.STOP.getValue())
                        .build()));
    }

    private void saveStopHistoryRecord(String conversationId, String content) {
        this.chatMemory.add(conversationId, new AssistantMessage(content));
    }

    /**
     * 打断流式输出
     * @param sessionId
     */
    @Override
    public void stop(String sessionId) {
        GENERATE_MAP.remove(sessionId);
    }
}

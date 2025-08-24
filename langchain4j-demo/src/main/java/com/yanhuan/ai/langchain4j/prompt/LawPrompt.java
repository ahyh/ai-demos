package com.yanhuan.ai.langchain4j.prompt;

import dev.langchain4j.model.input.structured.StructuredPrompt;
import lombok.Data;

/**
 * 把prompt封装到一个类中
 */
@Data
@StructuredPrompt("请根据中国{{legal}}法律，解答以下问题：{{question}}, 回答字数限制在{{wordLimit}}以内，以{{format}}格式返回")
public class LawPrompt {

    private String legal;
    private String question;
    private int wordLimit;
    private String format;

}

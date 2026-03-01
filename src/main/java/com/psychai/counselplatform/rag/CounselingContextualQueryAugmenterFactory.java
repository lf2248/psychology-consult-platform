package com.psychai.counselplatform.rag;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;

/**
 * 鍒涘缓涓婁笅鏂囨煡璇㈠寮哄櫒鐨勫伐鍘? */
public class CounselingContextualQueryAugmenterFactory {

    public static ContextualQueryAugmenter createInstance() {
        PromptTemplate emptyContextPromptTemplate = new PromptTemplate("""
                抱歉，当前知识库没有检索到足够相关的资料。
                我会基于通用心理健康与沟通技巧给出建议；如果问题对日常生活影响较大，建议进一步寻求线下专业心理咨询支持。
                """);
        return ContextualQueryAugmenter.builder()
                .allowEmptyContext(false)
                .emptyContextPromptTemplate(emptyContextPromptTemplate)
                .build();
    }
}

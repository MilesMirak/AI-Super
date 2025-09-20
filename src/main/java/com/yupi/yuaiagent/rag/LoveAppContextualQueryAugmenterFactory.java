package com.yupi.yuaiagent.rag;


import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;

/**
 * 创建上下文查询增强器工厂
 */
public class LoveAppContextualQueryAugmenterFactory {
    /**
     * 创建自定义上下文查询增强器
     * @return
     */
    public static ContextualQueryAugmenter createLoveAppContextualQueryAugmenter(){
        PromptTemplate promptTemplate = new PromptTemplate("""
                你应该输出下面的内容：
                抱歉，我只能回答恋爱相关的问题，别的没办法帮到您哦，
                有问题可以联系客服电话：1888822222
                """);
        return ContextualQueryAugmenter.builder()
                //不允许空的上下文
                .allowEmptyContext(false)
                //创建空的上下文提示
                .emptyContextPromptTemplate(promptTemplate)
                .build();
    }
}


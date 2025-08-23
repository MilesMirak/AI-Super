package com.yupi.yuaiagent.demo.invoke;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatLanguageModel;

/**
 * langchain4j方式调用
 */
public class LangChainAiInvoke {
    public static void main(String[] args) {
        ChatLanguageModel qwenChatModel = QwenChatModel.builder()
                .apiKey(testAPIKey.apiKey)
                .modelName("qwen-plus")
                .build();
        String value = qwenChatModel.chat("今天北京天气如何");
        System.out.println(value);
    }
}

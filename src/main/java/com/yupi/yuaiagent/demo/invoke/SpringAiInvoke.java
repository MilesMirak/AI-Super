package com.yupi.yuaiagent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Spring AI方式调用
 */
//@Component
public class SpringAiInvoke implements CommandLineRunner {
    //springai 通过名称优先引入，名称没有才类型
    @Resource
    private ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        AssistantMessage assistantMessage = dashscopeChatModel.call(new Prompt("你好，今天深圳适合出门吗"))
                .getResult()
                .getOutput();
        System.out.println(assistantMessage);
    }
}

package com.yupi.yuaiagent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;


@SpringBootTest
class LoveAppTest {

    @Resource
    private LoveApp loveApp;
//    @Test
//    void TestChat() {
//        String chatId = UUID.randomUUID().toString();
//        //第一轮
//        String message = "你好，我是小明";
//        String result = loveApp.doChat(message, chatId);
//        //第二轮
//        message = "如何让另一半（小美）更喜欢我";
//        result = loveApp.doChat(message, chatId);
//        //断言判断是否为空
//        Assertions.assertNotNull( result);
//        //第三轮
//        message = "我的另一半是谁?刚刚和你说过的";
//        result = loveApp.doChat(message, chatId);
//        //断言判断是否为空
//        Assertions.assertNotNull( result);
//    }
//
//    @Test
//    void doChatWithReport() {
//        String chatId = UUID.randomUUID().toString();
//        String message = "你好，我是小明,我想让另一半（小美）更爱我，我该如何做";
//        LoveApp.LoverReport loverReport = loveApp.doChatWithReport(message, chatId);
//        Assertions.assertNotNull(loverReport);
//    }

    @Test
    void doChatWithRag() {
        String chatId = UUID.randomUUID().toString();
        String message = "我已经结婚了，但是婚后关系不太亲密，怎么办?";
        String s = loveApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(s);
    }
}
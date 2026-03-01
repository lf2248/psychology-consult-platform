package com.psychai.counselplatform.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled("Requires external LLM credentials (DashScope/Ollama) to run.")
class CounselingAppTest {

    @Resource
    private CounselingApp counselingApp;

    @Test
    void testChat() {
        String chatId = UUID.randomUUID().toString();
        String answer = counselingApp.doChat("你好，我最近压力有点大，晚上睡不着。", chatId);
        assertNotNull(answer);
    }
}

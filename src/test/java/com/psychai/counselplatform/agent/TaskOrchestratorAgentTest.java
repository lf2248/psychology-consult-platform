package com.psychai.counselplatform.agent;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled("Requires external tools and LLM credentials to run.")
class TaskOrchestratorAgentTest {

    @Resource
    private TaskOrchestratorAgent taskOrchestratorAgent;

    @Test
    void run() {
        String answer = taskOrchestratorAgent.run("请帮我制定一个可执行的减压计划（包含睡眠、运动、呼吸练习）。");
        assertNotNull(answer);
    }
}

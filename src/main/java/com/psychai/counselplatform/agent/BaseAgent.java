package com.psychai.counselplatform.agent;

import cn.hutool.core.util.StrUtil;
import com.psychai.counselplatform.agent.model.AgentState;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Base agent class that manages state and a step-based execution loop.
 */
@Data
@Slf4j
public abstract class BaseAgent {

    private String name;
    private String systemPrompt;
    private String nextStepPrompt;

    private AgentState state = AgentState.IDLE;
    private int currentStep = 0;
    private int maxSteps = 10;

    private ChatClient chatClient;
    private List<Message> messageList = new ArrayList<>();

    public String run(String userPrompt) {
        validateBeforeRun(userPrompt);

        state = AgentState.RUNNING;
        messageList.add(new UserMessage(userPrompt));

        List<String> results = new ArrayList<>();
        try {
            for (int i = 0; i < maxSteps && state != AgentState.FINISHED; i++) {
                int stepNumber = i + 1;
                currentStep = stepNumber;
                log.info("Executing step {}/{}", stepNumber, maxSteps);
                String stepResult = step();
                results.add("Step " + stepNumber + ": " + stepResult);
            }

            if (state != AgentState.FINISHED) {
                state = AgentState.FINISHED;
                results.add("Terminated: reached max steps (" + maxSteps + ")");
            }

            return String.join("\n", results);
        } catch (Exception e) {
            state = AgentState.ERROR;
            log.error("Error executing agent", e);
            return "Execution error: " + e.getMessage();
        } finally {
            cleanup();
        }
    }

    public SseEmitter runStream(String userPrompt) {
        SseEmitter sseEmitter = new SseEmitter(300000L);

        CompletableFuture.runAsync(() -> {
            try {
                validateBeforeRun(userPrompt);
            } catch (Exception e) {
                try {
                    sseEmitter.send("Error: " + e.getMessage());
                } catch (IOException ignored) {
                }
                sseEmitter.complete();
                return;
            }

            state = AgentState.RUNNING;
            messageList.add(new UserMessage(userPrompt));

            try {
                for (int i = 0; i < maxSteps && state != AgentState.FINISHED; i++) {
                    int stepNumber = i + 1;
                    currentStep = stepNumber;
                    log.info("Executing step {}/{}", stepNumber, maxSteps);
                    String stepResult = step();
                    String result = "Step " + stepNumber + ": " + stepResult;
                    sseEmitter.send(result);
                }

                if (state != AgentState.FINISHED) {
                    state = AgentState.FINISHED;
                    sseEmitter.send("Done: reached max steps (" + maxSteps + ")");
                }

                sseEmitter.send("[DONE]");
                sseEmitter.complete();
            } catch (Exception e) {
                state = AgentState.ERROR;
                log.error("Error executing agent", e);
                try {
                    sseEmitter.send("Error: " + e.getMessage());
                } catch (IOException ignored) {
                }
                sseEmitter.complete();
            } finally {
                cleanup();
            }
        });

        sseEmitter.onTimeout(() -> {
            state = AgentState.ERROR;
            cleanup();
            log.warn("SSE connection timeout");
        });
        sseEmitter.onCompletion(() -> {
            if (state == AgentState.RUNNING) {
                state = AgentState.FINISHED;
            }
            cleanup();
        });

        return sseEmitter;
    }

    private void validateBeforeRun(String userPrompt) {
        if (state != AgentState.IDLE) {
            throw new IllegalStateException("Cannot run agent from state: " + state);
        }
        if (StrUtil.isBlank(userPrompt)) {
            throw new IllegalArgumentException("Cannot run agent with empty user prompt");
        }
    }

    public abstract String step();

    protected void cleanup() {
        // optional override
    }
}


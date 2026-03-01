package com.psychai.counselplatform.agent;

import com.psychai.counselplatform.advisor.MyLoggerAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.publisher.Flux;

import java.io.IOException;

/**
 * A task-oriented agent with planning and tool-calling capability.
 */
@Component
public class TaskOrchestratorAgent {

    private final ToolCallback[] toolCallbacks;
    private final ChatClient chatClient;

    public TaskOrchestratorAgent(ToolCallback[] allTools, ChatModel dashscopeChatModel) {
        this.toolCallbacks = allTools;
        this.chatClient = ChatClient.builder(dashscopeChatModel)
                .defaultSystem("""
                        You are TaskOrchestrator, an AI agent that plans and executes multi-step tasks safely and efficiently.
                        You can call available tools when needed, summarize results, and propose next steps.
                        """)
                .defaultAdvisors(new MyLoggerAdvisor())
                .build();
    }

    public String run(String message) {
        ChatResponse chatResponse = chatClient
                .prompt()
                .user(message)
                .toolCallbacks(toolCallbacks)
                .call()
                .chatResponse();
        return chatResponse.getResult().getOutput().getText();
    }

    public SseEmitter runStream(String message) {
        SseEmitter sseEmitter = new SseEmitter(300000L);
        Flux<String> flux = chatClient
                .prompt()
                .user(message)
                .toolCallbacks(toolCallbacks)
                .stream()
                .content();

        flux.subscribe(chunk -> {
                    try {
                        sseEmitter.send(chunk);
                    } catch (IOException e) {
                        sseEmitter.completeWithError(e);
                    }
                },
                sseEmitter::completeWithError,
                () -> {
                    try {
                        sseEmitter.send("[DONE]");
                    } catch (IOException ignored) {
                    }
                    sseEmitter.complete();
                });
        return sseEmitter;
    }
}

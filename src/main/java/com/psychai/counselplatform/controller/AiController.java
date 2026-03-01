package com.psychai.counselplatform.controller;

import com.psychai.counselplatform.agent.TaskOrchestratorAgent;
import com.psychai.counselplatform.app.CounselingApp;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.publisher.Flux;

import java.io.IOException;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private CounselingApp counselingApp;

    @Resource
    private ToolCallback[] allTools;

    @Resource
    private ChatModel dashscopeChatModel;

    /**
     * 鍚屾璋冪敤 AI 鎭嬬埍澶у笀搴旂敤
     *
     * @param message
     * @param chatId
     * @return
     */
    @GetMapping("/counsel/chat/sync")
    public String doChatWithCounselSync(String message, String chatId) {
        return counselingApp.doChat(message, chatId);
    }

    /**
     * SSE 娴佸紡璋冪敤 AI 鎭嬬埍澶у笀搴旂敤
     *
     * @param message
     * @param chatId
     * @return
     */
    @GetMapping(value = "/counsel/chat/sse", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> doChatWithCounselSse(String message, String chatId) {
        return counselingApp.doChatByStream(message, chatId);
    }

    /**
     * SSE 娴佸紡璋冪敤 AI 鎭嬬埍澶у笀搴旂敤
     *
     * @param message
     * @param chatId
     * @return
     */
    @GetMapping(value = "/counsel/chat/server_sent_event")
    public Flux<ServerSentEvent<String>> doChatWithCounselServerSentEvent(String message, String chatId) {
        return counselingApp.doChatByStream(message, chatId)
                .map(chunk -> ServerSentEvent.<String>builder()
                        .data(chunk)
                        .build());
    }

    /**
     * SSE 娴佸紡璋冪敤 AI 鎭嬬埍澶у笀搴旂敤
     *
     * @param message
     * @param chatId
     * @return
     */
    @GetMapping(value = "/counsel/chat/sse_emitter")
    public SseEmitter doChatWithCounselSseEmitter(String message, String chatId) {
        // 鍒涘缓涓€涓秴鏃舵椂闂磋緝闀跨殑 SseEmitter
        SseEmitter sseEmitter = new SseEmitter(180000L); // 3 鍒嗛挓瓒呮椂
        // 鑾峰彇 Flux 鍝嶅簲寮忔暟鎹祦骞朵笖鐩存帴閫氳繃璁㈤槄鎺ㄩ€佺粰 SseEmitter
        counselingApp.doChatByStream(message, chatId)
                .subscribe(chunk -> {
                    try {
                        sseEmitter.send(chunk);
                    } catch (IOException e) {
                        sseEmitter.completeWithError(e);
                    }
                }, sseEmitter::completeWithError, sseEmitter::complete);
        // 杩斿洖
        return sseEmitter;
    }

    /**
     * 娴佸紡璋冪敤 Manus 瓒呯骇鏅鸿兘浣?     *
     * @param message
     * @return
     */
    @GetMapping("/agent/chat")
    public SseEmitter doChatWithTaskAgent(String message) {
        TaskOrchestratorAgent agent = new TaskOrchestratorAgent(allTools, dashscopeChatModel);
        return agent.runStream(message);
    }
}

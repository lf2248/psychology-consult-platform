package com.psychai.counselplatform.tools;

import org.springframework.ai.tool.annotation.Tool;

/**
 * 缁堟宸ュ叿锛堜綔鐢ㄦ槸璁╄嚜涓昏鍒掓櫤鑳戒綋鑳藉鍚堢悊鍦颁腑鏂級
 */
public class TerminateTool {

    @Tool(description = """
            Terminate the interaction when the request is met OR if the assistant cannot proceed further with the task.
            "When you have finished all the tasks, call this tool to end the work.
            """)
    public String doTerminate() {
        return "浠诲姟缁撴潫";
    }
}

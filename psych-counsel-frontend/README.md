# AI 心理咨询平台（前端）

基于 Vue 3 + Vite 的前端页面，提供两类入口：

- 心理咨询助手：心理科普问答、情绪疏导、调节方案推荐（SSE 流式输出）
- 任务智能体：多步骤规划与工具调用（可选功能，SSE 流式输出）

## 开发

```bash
npm install
npm run dev
```

## 后端接口（默认后端：`http://localhost:8123`）

- `/api/ai/counsel/chat/sse`
- `/api/ai/agent/chat`


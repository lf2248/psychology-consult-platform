# AI 心理咨询平台（RAG 增强）

面向专业心理服务场景的 AI 心理咨询平台，通过心理知识库构建与 RAG（检索增强生成）技术，缓解通用大模型在垂直领域的专业度不足、内容不规范与幻觉等问题，提供：

- 心理科普问答
- 情绪疏导与支持性对话
- 调节方案推荐（睡眠、压力管理、行为激活等）

重要提示：本项目用于心理健康科普与支持性建议，不替代专业诊断或治疗；如出现危机风险，请立即联系当地紧急服务或危机干预热线，并尽快寻求专业帮助。

## 模块

- 后端：Spring Boot 3 + Spring AI（SSE 流式对话、RAG 向量检索、工具调用/MCP）
- 前端：`psych-counsel-frontend`（Vue 3 + Vite）
- MCP 服务（可选）：`image-search-mcp-server`

## 快速开始（后端）

环境：JDK 21、Maven Wrapper。

```bash
# 在项目根目录执行
./mvnw -DskipTests package
./mvnw spring-boot:run
```

默认端口：`8123`，接口前缀：`/api`。

## 接口

- 心理咨询助手（SSE）：`GET /api/ai/counsel/chat/sse?message=...&chatId=...`
- 任务智能体（SSE）：`GET /api/ai/agent/chat?message=...`



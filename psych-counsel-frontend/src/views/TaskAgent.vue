<template>
  <div class="page">
    <header class="topbar">
      <button class="back" @click="goHome">返回</button>
      <div class="topbarMain">
        <div class="title">任务智能体</div>
        <div class="meta">支持多步骤规划与工具调用（可选功能）</div>
      </div>
    </header>

    <main class="main">
      <ChatRoom
        :messages="messages"
        :connection-status="connectionStatus"
        ai-type="agent"
        placeholder="请输入你的任务需求（例如：制定一份两周减压计划）"
        @send-message="sendMessage"
      />
    </main>

    <AppFooter />
  </div>
</template>

<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import AppFooter from '../components/AppFooter.vue'
import ChatRoom from '../components/ChatRoom.vue'
import { chatWithTaskAgent } from '../api'

const router = useRouter()
const goHome = () => router.push('/')

const messages = ref([])
const connectionStatus = ref('disconnected')
let eventSource = null

const addMessage = (content, isUser) => {
  messages.value.push({ content, isUser, time: Date.now() })
}

const sendMessage = (message) => {
  addMessage(message, true)

  if (eventSource) eventSource.close()

  const aiMessageIndex = messages.value.length
  addMessage('', false)

  connectionStatus.value = 'connecting'
  eventSource = chatWithTaskAgent(message)

  eventSource.onmessage = (event) => {
    const data = event.data
    if (data && data !== '[DONE]' && aiMessageIndex < messages.value.length) {
      messages.value[aiMessageIndex].content += data
    }
    if (data === '[DONE]') {
      connectionStatus.value = 'disconnected'
      eventSource.close()
    }
  }

  eventSource.onerror = () => {
    connectionStatus.value = 'error'
    eventSource.close()
  }
}

onMounted(() => {
  addMessage(
    '你好，我是任务智能体。你可以告诉我目标、约束条件与期望输出格式，我会分步骤完成。',
    false
  )
})

onBeforeUnmount(() => {
  if (eventSource) eventSource.close()
})
</script>

<style scoped>
.page {
  min-height: 100vh;
  background: #f6f7fb;
  display: flex;
  flex-direction: column;
}
.topbar {
  display: flex;
  gap: 12px;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #e5e7eb;
  background: #ffffff;
}
.back {
  border: 1px solid #e5e7eb;
  background: #fff;
  padding: 8px 12px;
  border-radius: 10px;
}
.topbarMain {
  display: flex;
  flex-direction: column;
  gap: 2px;
}
.title {
  font-weight: 700;
  color: #111827;
}
.meta {
  font-size: 12px;
  color: #6b7280;
}
.main {
  width: min(960px, 100%);
  margin: 0 auto;
  padding: 18px 20px 40px;
  flex: 1;
}
</style>


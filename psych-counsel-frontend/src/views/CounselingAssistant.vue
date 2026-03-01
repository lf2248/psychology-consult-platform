<template>
  <div class="page">
    <header class="topbar">
      <button class="back" @click="goHome">返回</button>
      <div class="topbarMain">
        <div class="title">心理咨询助手</div>
        <div class="meta">会话ID：{{ chatId }}</div>
      </div>
    </header>

    <main class="main">
      <ChatRoom
        :messages="messages"
        :connection-status="connectionStatus"
        ai-type="counsel"
        placeholder="请描述你的困扰（例如：最近压力很大，睡不着……）"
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
import { chatWithCounseling } from '../api'

const router = useRouter()
const goHome = () => router.push('/')

const messages = ref([])
const chatId = ref('')
const connectionStatus = ref('disconnected')
let eventSource = null

const generateChatId = () =>
  `counsel_${Math.random().toString(36).substring(2, 10)}`

const addMessage = (content, isUser) => {
  messages.value.push({ content, isUser, time: Date.now() })
}

const sendMessage = (message) => {
  addMessage(message, true)

  if (eventSource) eventSource.close()

  const aiMessageIndex = messages.value.length
  addMessage('', false)

  connectionStatus.value = 'connecting'
  eventSource = chatWithCounseling(message, chatId.value)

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
  chatId.value = generateChatId()
  addMessage(
    '你好，我是心理咨询助手。你可以先告诉我：发生了什么？你此刻最强烈的情绪是什么（0-10分）？',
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


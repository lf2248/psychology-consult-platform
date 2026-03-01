<template>
  <div class="wrap">
    <div ref="messagesEl" class="messages">
      <div v-for="(msg, idx) in messages" :key="idx" class="row" :class="{ user: msg.isUser }">
        <div v-if="!msg.isUser" class="avatar">
          <AiAvatarFallback :type="aiType" />
        </div>
        <div class="bubble">
          <div class="content">{{ msg.content }}</div>
          <div class="time">{{ formatTime(msg.time) }}</div>
        </div>
        <div v-if="msg.isUser" class="avatar userAvatar">我</div>
      </div>
    </div>

    <div class="inputBar">
      <textarea
        v-model="input"
        class="input"
        :placeholder="placeholder"
        :disabled="connectionStatus === 'connecting'"
        @keydown.enter.exact.prevent="send"
        @keydown.enter.shift.exact.stop
      />
      <button class="send" :disabled="connectionStatus === 'connecting' || !input.trim()" @click="send">
        发送
      </button>
    </div>
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref, watch } from 'vue'
import AiAvatarFallback from './AiAvatarFallback.vue'

const props = defineProps({
  messages: { type: Array, default: () => [] },
  connectionStatus: { type: String, default: 'disconnected' },
  aiType: { type: String, default: 'counsel' },
  placeholder: { type: String, default: '请输入内容…' }
})

const emit = defineEmits(['send-message'])

const input = ref('')
const messagesEl = ref(null)

const send = () => {
  const text = input.value.trim()
  if (!text) return
  emit('send-message', text)
  input.value = ''
}

const formatTime = (ts) => {
  const date = new Date(ts)
  return date.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' })
}

const scrollToBottom = async () => {
  await nextTick()
  if (!messagesEl.value) return
  messagesEl.value.scrollTop = messagesEl.value.scrollHeight
}

watch(
  () => props.messages.map((m) => m.content).join(''),
  () => scrollToBottom()
)

onMounted(() => scrollToBottom())
</script>

<style scoped>
.wrap {
  display: flex;
  flex-direction: column;
  height: 70vh;
  min-height: 560px;
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  overflow: hidden;
}
.messages {
  flex: 1;
  overflow-y: auto;
  padding: 16px;
  background: #fafafa;
}
.row {
  display: flex;
  align-items: flex-end;
  gap: 10px;
  margin-bottom: 12px;
  max-width: 100%;
}
.row.user {
  justify-content: flex-end;
}
.avatar {
  width: 34px;
  height: 34px;
  border-radius: 50%;
  overflow: hidden;
  flex: 0 0 auto;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #e5e7eb;
  color: #111827;
  font-weight: 700;
  font-size: 14px;
}
.userAvatar {
  background: #111827;
  color: #fff;
}
.bubble {
  max-width: min(760px, 78%);
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  padding: 10px 12px;
  box-shadow: 0 4px 10px rgba(17, 24, 39, 0.04);
}
.row.user .bubble {
  background: #111827;
  border-color: #111827;
  color: #fff;
}
.content {
  white-space: pre-wrap;
  line-height: 1.6;
}
.time {
  margin-top: 6px;
  font-size: 12px;
  opacity: 0.7;
}
.inputBar {
  display: flex;
  gap: 10px;
  padding: 12px;
  border-top: 1px solid #e5e7eb;
  background: #ffffff;
}
.input {
  flex: 1;
  resize: none;
  border: 1px solid #e5e7eb;
  border-radius: 12px;
  padding: 10px 12px;
  min-height: 48px;
  outline: none;
}
.send {
  border: none;
  background: #2563eb;
  color: #fff;
  padding: 0 16px;
  border-radius: 12px;
}
.send:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>


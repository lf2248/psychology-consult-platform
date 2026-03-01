<template>
  <div class="page">
    <header class="header">
      <h1 class="title">AI心理咨询平台</h1>
      <p class="subtitle">心理科普问答 · 情绪疏导 · 调节方案推荐</p>
    </header>

    <main class="grid">
      <button class="card" @click="go('/counseling')">
        <div class="cardTitle">心理咨询助手</div>
        <div class="cardDesc">适合：焦虑/压力/失眠等困扰的梳理与自我调节建议</div>
      </button>

      <button class="card" @click="go('/task-agent')">
        <div class="cardTitle">任务智能体</div>
        <div class="cardDesc">适合：需要多步骤规划与工具调用的任务（可选功能）</div>
      </button>
    </main>

    <AppFooter />
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import AppFooter from '../components/AppFooter.vue'

const router = useRouter()
const go = (path) => router.push(path)
</script>

<style scoped>
.page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f6f7fb;
}
.header {
  padding: 48px 20px 24px;
  text-align: center;
}
.title {
  font-size: 32px;
  font-weight: 700;
  letter-spacing: 0.5px;
  color: #111827;
}
.subtitle {
  margin-top: 10px;
  color: #4b5563;
}
.grid {
  width: min(960px, 100%);
  margin: 0 auto;
  padding: 18px 20px 40px;
  display: grid;
  gap: 16px;
  grid-template-columns: repeat(2, minmax(0, 1fr));
}
.card {
  text-align: left;
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  padding: 18px;
  transition: transform 0.12s ease, box-shadow 0.12s ease;
}
.card:hover {
  transform: translateY(-1px);
  box-shadow: 0 8px 24px rgba(17, 24, 39, 0.08);
}
.cardTitle {
  font-size: 18px;
  font-weight: 700;
  color: #111827;
}
.cardDesc {
  margin-top: 8px;
  line-height: 1.5;
  color: #4b5563;
}
@media (max-width: 800px) {
  .grid {
    grid-template-columns: 1fr;
  }
}
</style>


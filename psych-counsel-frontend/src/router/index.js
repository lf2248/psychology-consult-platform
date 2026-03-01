import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: {
      title: '首页 - AI心理咨询平台',
      description: '面向专业心理服务场景的 AI 心理咨询平台，提供心理科普问答、情绪疏导与调节方案推荐。'
    }
  },
  {
    path: '/counseling',
    name: 'CounselingAssistant',
    component: () => import('../views/CounselingAssistant.vue'),
    meta: {
      title: '心理咨询助手 - AI心理咨询平台',
      description: '心理科普问答、情绪疏导、调节方案推荐，支持流式对话。'
    }
  },
  {
    path: '/task-agent',
    name: 'TaskAgent',
    component: () => import('../views/TaskAgent.vue'),
    meta: {
      title: '任务智能体 - AI心理咨询平台',
      description: '支持多步骤规划与工具调用的任务智能体（可选功能）。'
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta?.title) document.title = to.meta.title
  next()
})

export default router


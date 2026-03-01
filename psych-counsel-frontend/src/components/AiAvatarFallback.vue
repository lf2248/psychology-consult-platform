<template>
  <div class="avatar" :class="type">
    <span v-if="type === 'counsel'">咨</span>
    <span v-else-if="type === 'agent'">智</span>
    <span v-else>AI</span>
  </div>
</template>

<script setup>
defineProps({
  type: {
    type: String,
    default: 'counsel'
  }
})
</script>

<style scoped>
.avatar {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  border-radius: 50%;
  color: #fff;
  font-weight: 800;
  user-select: none;
}
.counsel {
  background: linear-gradient(135deg, #22c55e, #16a34a);
}
.agent {
  background: linear-gradient(135deg, #3b82f6, #2563eb);
}
</style>


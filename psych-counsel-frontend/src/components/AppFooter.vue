<template>
  <footer class="footer">
    <div class="inner">
      <div class="brand">AI心理咨询平台</div>
      <div class="hint">
        本平台仅提供心理科普与支持性建议，不替代专业诊断或治疗；如出现危机风险，请立即联系当地紧急服务或危机干预热线。
      </div>
      <div class="copy">© {{ year }}</div>
    </div>
  </footer>
</template>

<script setup>
const year = new Date().getFullYear()
</script>

<style scoped>
.footer {
  border-top: 1px solid #e5e7eb;
  background: #ffffff;
  color: #6b7280;
}
.inner {
  width: min(960px, 100%);
  margin: 0 auto;
  padding: 18px 20px;
  display: grid;
  gap: 10px;
}
.brand {
  font-weight: 800;
  color: #111827;
}
.hint {
  line-height: 1.6;
  font-size: 12px;
}
.copy {
  font-size: 12px;
}
</style>


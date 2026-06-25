<template>
  <footer class="footer-wrapper">
    <div class="footer-inner">
      <div class="footer-info">
        <div class="footer-brand">
          <div class="footer-logo">
            <svg viewBox="0 0 40 40" width="32" height="32" fill="none">
              <rect width="40" height="40" rx="8" fill="white"/>
              <text x="20" y="28" text-anchor="middle" fill="#1a73e8" font-size="22" font-weight="bold" font-family="sans-serif">理</text>
            </svg>
          </div>
          <span class="footer-title">智慧理学院</span>
        </div>
        <div class="footer-contact">
          <div class="contact-item">
            <el-icon><Location /></el-icon>
            <span>北京市海淀区学院路XX号 智慧理学院</span>
          </div>
          <div class="contact-item">
            <el-icon><Phone /></el-icon>
            <span>010-XXXXXXXX</span>
          </div>
          <div class="contact-item">
            <el-icon><Message /></el-icon>
            <span>contact@lixueyuan.edu.cn</span>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p>&copy; 2024 智慧理学院 版权所有 | 京ICP备XXXXXXXX号</p>
      </div>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
.footer-wrapper {
  background: linear-gradient(135deg, #1a73e8 0%, #1557b0 100%);
  color: #fff;
  padding-top: 40px;
}

.footer-inner {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.footer-info {
  display: flex;
  flex-direction: column;
  gap: 20px;
  padding-bottom: 24px;
}

.footer-brand {
  display: flex;
  align-items: center;
  gap: 12px;
}

.footer-title {
  font-size: 22px;
  font-weight: 700;
}

.footer-contact {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  opacity: 0.9;
}

.contact-item .el-icon {
  font-size: 16px;
}

.footer-bottom {
  border-top: 1px solid rgba(255, 255, 255, 0.2);
  padding: 16px 0;
  text-align: center;
  font-size: 13px;
  opacity: 0.8;
}

.footer-bottom p {
  margin: 0;
}
</style>

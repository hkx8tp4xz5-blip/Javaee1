<template>
  <div class="dashboard-page">
    <!-- 欢迎信息 -->
    <div class="welcome-section fade-in">
      <h2 class="dashboard-title">控制台</h2>
      <p class="dashboard-welcome">欢迎回来，<strong>{{ authStore.username || '管理员' }}</strong>。今天也是充满收获的一天！</p>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card stat-card-news fade-in delay-1">
        <div class="stat-bg"></div>
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon :size="28"><List /></el-icon>
          </div>
          <div class="stat-info">
            <span class="stat-value">{{ stats.newsCount }}</span>
            <span class="stat-label">新闻总数</span>
          </div>
        </div>
      </div>

      <div class="stat-card stat-card-teacher fade-in delay-2">
        <div class="stat-bg"></div>
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon :size="28"><UserFilled /></el-icon>
          </div>
          <div class="stat-info">
            <span class="stat-value">{{ stats.teacherCount }}</span>
            <span class="stat-label">教师总数</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 快速入口 -->
    <div class="section-wrapper fade-in delay-3">
      <h3 class="section-label">快捷操作</h3>
      <div class="quick-actions">
        <div class="action-card" @click="$router.push('/admin/news')">
          <div class="action-icon news-action">
            <el-icon :size="24"><Edit /></el-icon>
          </div>
          <div class="action-text">
            <span class="action-title">新闻管理</span>
            <span class="action-desc">发布与编辑通知公告</span>
          </div>
        </div>
        <div class="action-card" @click="$router.push('/admin/teachers')">
          <div class="action-icon teacher-action">
            <el-icon :size="24"><User /></el-icon>
          </div>
          <div class="action-text">
            <span class="action-title">教师管理</span>
            <span class="action-desc">管理师资信息</span>
          </div>
        </div>
        <div class="action-card" @click="$router.push('/admin/about')">
          <div class="action-icon about-action">
            <el-icon :size="24"><InfoFilled /></el-icon>
          </div>
          <div class="action-text">
            <span class="action-title">编辑简介</span>
            <span class="action-desc">更新学院介绍内容</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useAuthStore } from '../../store/auth'
import newsApi from '../../api/news'
import teacherApi from '../../api/teacher'

const authStore = useAuthStore()

const stats = ref({
  newsCount: 0,
  teacherCount: 0
})

onMounted(async () => {
  try {
    const newsRes = await newsApi.getList({ page: 1, pageSize: 1 })
    stats.value.newsCount = newsRes.total || newsRes.count || 0
  } catch (e) {
    console.error('获取新闻统计失败', e)
  }

  try {
    const teacherRes = await teacherApi.getList()
    const list = Array.isArray(teacherRes) ? teacherRes : teacherRes.records || teacherRes.data || []
    stats.value.teacherCount = list.length
  } catch (e) {
    console.error('获取教师统计失败', e)
  }
})
</script>

<style scoped>
.dashboard-page {
  max-width: 900px;
}

/* ========== 欢迎信息 ========== */
.welcome-section {
  margin-bottom: 32px;
}

.dashboard-title {
  font-family: var(--font-display);
  font-size: 26px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 8px;
}

.dashboard-welcome {
  font-size: var(--text-sm);
  color: var(--text-secondary);
}

.dashboard-welcome strong {
  color: var(--text-primary);
  font-weight: 600;
}

/* ========== 统计卡片 ========== */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-bottom: 40px;
}

.stat-card {
  position: relative;
  border-radius: var(--radius-md);
  overflow: hidden;
  padding: 28px 24px;
  cursor: default;
  transition: all var(--transition-base);
}

.stat-card:hover {
  transform: translateY(-3px);
  box-shadow: var(--shadow-lg);
}

.stat-bg {
  position: absolute;
  inset: 0;
  opacity: 0.90;
  z-index: 0;
}

.stat-card-news .stat-bg {
  background: linear-gradient(135deg, #1a73e8 0%, #0d47a1 100%);
}

.stat-card-teacher .stat-bg {
  background: linear-gradient(135deg, #34a853 0%, #1e7e34 100%);
}

.stat-content {
  position: relative;
  z-index: 1;
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 14px;
  background: rgba(255, 255, 255, 0.18);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  backdrop-filter: blur(4px);
}

.stat-info {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-size: 34px;
  font-weight: 700;
  color: #fff;
  line-height: 1.2;
  font-family: var(--font-display);
}

.stat-label {
  font-size: var(--text-sm);
  color: rgba(255, 255, 255, 0.75);
  margin-top: 4px;
}

/* ========== 快捷操作 ========== */
.section-wrapper {
  margin-bottom: 32px;
}

.section-label {
  font-family: var(--font-display);
  font-size: 17px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 20px;
}

.quick-actions {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.action-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 24px 20px;
  background: var(--bg-white);
  border-radius: var(--radius-md);
  border: 1px solid var(--border-light);
  box-shadow: var(--shadow-sm);
  cursor: pointer;
  transition: all var(--transition-base);
}

.action-card:hover {
  transform: translateY(-3px);
  box-shadow: var(--shadow-lg);
  border-color: rgba(26, 115, 232, 0.15);
}

.action-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.news-action {
  background: var(--primary-light);
  color: var(--primary);
}

.teacher-action {
  background: rgba(52, 168, 83, 0.08);
  color: #34a853;
}

.about-action {
  background: rgba(212, 168, 67, 0.10);
  color: var(--accent-gold);
}

.action-text {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.action-title {
  font-size: var(--text-base);
  font-weight: 600;
  color: var(--text-primary);
}

.action-desc {
  font-size: var(--text-xs);
  color: var(--text-muted);
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
    gap: 16px;
  }

  .quick-actions {
    grid-template-columns: 1fr;
    gap: 12px;
  }
}
</style>

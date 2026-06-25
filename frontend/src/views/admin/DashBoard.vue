<template>
  <div class="dashboard-page">
    <h2 class="dashboard-title">控制台</h2>
    <p class="dashboard-welcome">欢迎回来，{{ authStore.username || '管理员' }}</p>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="card stat-card">
        <div class="stat-icon news-icon">
          <el-icon :size="32"><List /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.newsCount }}</span>
          <span class="stat-label">新闻总数</span>
        </div>
      </div>

      <div class="card stat-card">
        <div class="stat-icon teacher-icon">
          <el-icon :size="32"><UserFilled /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.teacherCount }}</span>
          <span class="stat-label">教师总数</span>
        </div>
      </div>
    </div>

    <!-- 快速入口 -->
    <h3 class="section-label">快捷操作</h3>
    <div class="quick-actions">
      <el-button type="primary" size="large" @click="$router.push('/admin/news')">
        <el-icon><Plus /></el-icon>
        管理新闻
      </el-button>
      <el-button type="success" size="large" @click="$router.push('/admin/teachers')">
        <el-icon><Plus /></el-icon>
        管理教师
      </el-button>
      <el-button type="warning" size="large" @click="$router.push('/admin/about')">
        <el-icon><Edit /></el-icon>
        编辑简介
      </el-button>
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

.dashboard-title {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
}

.dashboard-welcome {
  font-size: 14px;
  color: #909399;
  margin-bottom: 32px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin-bottom: 32px;
}

.stat-card {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 28px 24px;
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.news-icon {
  background: #f0f4ff;
  color: #1a73e8;
}

.teacher-icon {
  background: #f0f9eb;
  color: #34a853;
}

.stat-info {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: #303133;
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 4px;
}

.section-label {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 16px;
}

.quick-actions {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}
</style>

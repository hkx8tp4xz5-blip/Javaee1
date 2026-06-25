<template>
  <div class="news-detail-page">
    <NavBar />

    <div class="page-container">
      <div v-loading="loading" class="card detail-wrapper">
        <!-- 返回按钮 -->
        <div class="back-bar">
          <el-button text @click="$router.back()">
            <el-icon><ArrowLeft /></el-icon>
            返回
          </el-button>
        </div>

        <template v-if="news">
          <h1 class="detail-title">{{ news.title }}</h1>
          <div class="detail-meta">
            <el-tag size="small" :type="tagType(news.category)">{{ news.category || '综合' }}</el-tag>
            <span class="meta-item">
              <el-icon><Clock /></el-icon>
              {{ formatDate(news.createTime || news.createdAt) }}
            </span>
            <span class="meta-item" v-if="news.author">
              <el-icon><User /></el-icon>
              {{ news.author }}
            </span>
          </div>
          <div class="detail-content" v-html="news.content"></div>
        </template>

        <el-empty v-else-if="!loading" description="新闻不存在" />
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import newsApi from '../api/news'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'

const route = useRoute()
const news = ref(null)
const loading = ref(true)

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')} ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}`
}

function tagType(category) {
  const map = { '通知公告': 'warning', '新闻动态': 'primary', '学术活动': 'success', '综合': 'info' }
  return map[category] || 'info'
}

onMounted(async () => {
  try {
    const res = await newsApi.getById(route.params.id)
    news.value = res.data || res
  } catch (e) {
    console.error('获取新闻详情失败', e)
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.news-detail-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.detail-wrapper {
  min-height: 400px;
}

.back-bar {
  margin-bottom: 20px;
}

.detail-title {
  font-size: 26px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 16px;
  line-height: 1.4;
}

.detail-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  padding-bottom: 20px;
  border-bottom: 1px solid #e4e7ed;
  margin-bottom: 24px;
  flex-wrap: wrap;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #909399;
}

.meta-item .el-icon {
  font-size: 14px;
}

/* 正文样式 */
:deep(.detail-content) {
  font-size: 16px;
  line-height: 1.8;
  color: #303133;
}

:deep(.detail-content h1),
:deep(.detail-content h2),
:deep(.detail-content h3) {
  margin: 24px 0 12px;
  color: #1a73e8;
}

:deep(.detail-content p) {
  margin-bottom: 16px;
}

:deep(.detail-content img) {
  max-width: 100%;
  border-radius: 8px;
  margin: 16px 0;
}

:deep(.detail-content ul),
:deep(.detail-content ol) {
  padding-left: 2em;
  margin-bottom: 16px;
}

:deep(.detail-content li) {
  margin-bottom: 8px;
}

:deep(.detail-content blockquote) {
  border-left: 4px solid #1a73e8;
  padding: 12px 20px;
  margin: 16px 0;
  background: #f0f4ff;
  border-radius: 0 8px 8px 0;
}

:deep(.detail-content table) {
  width: 100%;
  border-collapse: collapse;
  margin: 16px 0;
}

:deep(.detail-content th),
:deep(.detail-content td) {
  border: 1px solid #e4e7ed;
  padding: 8px 12px;
  text-align: left;
}

:deep(.detail-content th) {
  background: #f0f4ff;
  font-weight: 600;
}
</style>

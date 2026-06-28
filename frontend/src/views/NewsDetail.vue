<template>
  <div class="news-detail-page">
    <NavBar />

    <div class="page-container">
      <!-- 面包屑导航 -->
      <div class="breadcrumb-wrapper fade-in">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item :to="{ path: '/news' }">通知公告</el-breadcrumb-item>
          <el-breadcrumb-item>{{ news?.title || '加载中...' }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>

      <!-- 正文区 -->
      <div class="detail-wrapper fade-in" v-loading="loading">
        <template v-if="news">
          <!-- 装饰分割线 -->
          <div class="detail-ornament">
            <span class="ornament-line"></span>
            <span class="ornament-diamond"></span>
            <span class="ornament-line"></span>
          </div>

          <!-- 标题 -->
          <h1 class="detail-title">{{ news.title }}</h1>

          <!-- 元信息 -->
          <div class="detail-meta">
            <el-tag
              :type="tagType(news.category)"
              size="small"
              effect="plain"
            >
              {{ news.category || '综合' }}
            </el-tag>
            <span class="meta-item">
              <el-icon><Clock /></el-icon>
              {{ formatDate(news.createTime || news.createdAt) }}
            </span>
            <span class="meta-item" v-if="news.author">
              <el-icon><User /></el-icon>
              {{ news.author }}
            </span>
            <span class="meta-item" v-if="news.viewCount !== undefined">
              <el-icon><View /></el-icon>
              {{ news.viewCount }} 次浏览
            </span>
          </div>

          <!-- 装饰分割线 -->
          <div class="meta-divider"></div>

          <!-- 正文内容 -->
          <div class="detail-content" v-html="news.content"></div>
        </template>

        <el-empty v-else-if="!loading" description="新闻不存在" />

        <!-- 底部返回 -->
        <div class="detail-bottom" v-if="news">
          <div class="bottom-divider">
            <span class="divider-icon">&#9670;</span>
          </div>
          <div class="bottom-actions">
            <el-button type="primary" plain @click="$router.push('/news')">
              <el-icon><ArrowLeft /></el-icon>
              返回列表
            </el-button>
            <el-button text @click="$router.back()">
              <el-icon><Back /></el-icon>
              返回上页
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ArrowLeft, Back, Clock, User, View } from '@element-plus/icons-vue'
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

/* ========== 面包屑 ========== */
.breadcrumb-wrapper {
  margin-bottom: 24px;
}

/* ========== 正文包装器 ========== */
.detail-wrapper {
  max-width: 720px;
  margin: 0 auto;
  min-height: 400px;
  padding: 0 16px;
}

/* ========== 装饰分割线（顶部） ========== */
.detail-ornament {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  margin-bottom: 24px;
}

.ornament-line {
  display: block;
  width: 60px;
  height: 1px;
  background: linear-gradient(90deg, transparent, var(--border-color), transparent);
}

.ornament-diamond {
  display: block;
  width: 8px;
  height: 8px;
  background: var(--accent-gold);
  transform: rotate(45deg);
  opacity: 0.6;
}

/* ========== 标题 ========== */
.detail-title {
  font-family: var(--font-display);
  font-size: 28px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.4;
  margin-bottom: 20px;
  text-align: center;
  letter-spacing: 0.02em;
}

/* ========== 元信息 ========== */
.detail-meta {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 20px;
  flex-wrap: wrap;
  margin-bottom: 24px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: var(--text-sm);
  color: var(--text-secondary);
}

.meta-item .el-icon {
  font-size: 14px;
}

.meta-divider {
  width: 80px;
  height: 2px;
  background: linear-gradient(90deg, var(--primary-light), var(--primary), var(--primary-light));
  margin: 0 auto 28px;
  border-radius: 2px;
}

/* ========== 正文内容 ========== */
:deep(.detail-content) {
  font-size: 16px;
  line-height: 2;
  color: var(--text-regular);
  max-width: 600px;
  margin: 0 auto;
}

:deep(.detail-content h1),
:deep(.detail-content h2),
:deep(.detail-content h3) {
  font-family: var(--font-display);
  margin: 28px 0 14px;
  color: var(--primary-dark);
  line-height: 1.4;
}

:deep(.detail-content h1) { font-size: 22px; }
:deep(.detail-content h2) { font-size: 19px; }
:deep(.detail-content h3) { font-size: 17px; }

:deep(.detail-content p) {
  margin-bottom: 16px;
  text-indent: 0;
}

:deep(.detail-content img) {
  max-width: 100%;
  height: auto;
  border-radius: var(--radius-md);
  margin: 20px auto;
  display: block;
  box-shadow: var(--shadow-md);
}

:deep(.detail-content a) {
  color: var(--primary);
  text-decoration: underline;
  text-underline-offset: 3px;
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
  border-left: 4px solid var(--primary);
  padding: 16px 24px;
  margin: 20px 0;
  background: var(--primary-light);
  border-radius: 0 var(--radius-sm) var(--radius-sm) 0;
  color: var(--text-regular);
  font-style: normal;
}

:deep(.detail-content table) {
  width: 100%;
  border-collapse: collapse;
  margin: 20px 0;
  border-radius: var(--radius-sm);
  overflow: hidden;
}

:deep(.detail-content th),
:deep(.detail-content td) {
  border: 1px solid var(--border-color);
  padding: 10px 14px;
  text-align: left;
  font-size: 14px;
}

:deep(.detail-content th) {
  background: var(--primary-light);
  font-weight: 600;
  color: var(--primary-dark);
}

:deep(.detail-content code) {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 3px;
  font-size: 14px;
  color: #d63384;
}

:deep(.detail-content pre) {
  background: #f8f9fa;
  padding: 16px 20px;
  border-radius: var(--radius-sm);
  overflow-x: auto;
  margin: 16px 0;
  border: 1px solid var(--border-light);
}

:deep(.detail-content pre code) {
  background: none;
  padding: 0;
  color: var(--text-regular);
}

/* ========== 底部 ========== */
.detail-bottom {
  margin-top: 48px;
  text-align: center;
}

.bottom-divider {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  margin-bottom: 24px;
}

.bottom-divider::before,
.bottom-divider::after {
  content: '';
  flex: 1;
  max-width: 120px;
  height: 1px;
  background: linear-gradient(90deg, transparent, var(--border-color));
}

.bottom-divider::after {
  background: linear-gradient(90deg, var(--border-color), transparent);
}

.divider-icon {
  color: var(--accent-gold);
  font-size: 10px;
  opacity: 0.5;
}

.bottom-actions {
  display: flex;
  justify-content: center;
  gap: 16px;
  flex-wrap: wrap;
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .detail-title {
    font-size: 22px;
  }

  .detail-wrapper {
    padding: 0 12px;
  }

  .detail-meta {
    gap: 12px;
  }

  :deep(.detail-content) {
    font-size: 15px;
  }
}

@media (max-width: 480px) {
  .detail-title {
    font-size: 19px;
  }
}
</style>

<template>
  <div class="home-page">
    <NavBar />
    <Banner />

    <div class="page-container">
      <!-- 最新新闻区域 -->
      <section class="section">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon class="title-icon"><TrendCharts /></el-icon>
            最新新闻
          </h2>
          <el-button text type="primary" @click="$router.push('/news')">
            查看全部 <el-icon><ArrowRight /></el-icon>
          </el-button>
        </div>
        <div class="news-list">
          <div
            v-for="item in latestNews"
            :key="item.id"
            class="news-item card"
            @click="$router.push(`/news/${item.id}`)"
          >
            <div class="news-meta">
              <el-tag size="small" :type="tagType(item.category)">{{ item.category || '综合' }}</el-tag>
              <span class="news-date">{{ formatDate(item.createTime || item.createdAt) }}</span>
            </div>
            <h3 class="news-title">{{ item.title }}</h3>
            <p class="news-summary">{{ item.summary || item.content?.slice(0, 120) || '' }}</p>
          </div>
          <el-empty v-if="!latestNews.length" description="暂无新闻" />
        </div>
      </section>

      <!-- 通知公告预览 -->
      <section class="section">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon class="title-icon"><Notification /></el-icon>
            通知公告
          </h2>
          <el-button text type="primary" @click="$router.push('/news')">
            查看全部 <el-icon><ArrowRight /></el-icon>
          </el-button>
        </div>
        <div class="notice-list">
          <div
            v-for="item in latestNotices"
            :key="item.id"
            class="notice-item"
            @click="$router.push(`/news/${item.id}`)"
          >
            <el-icon class="notice-icon"><Document /></el-icon>
            <span class="notice-title">{{ item.title }}</span>
            <span class="notice-date">{{ formatDate(item.createTime || item.createdAt) }}</span>
          </div>
          <el-empty v-if="!latestNotices.length" description="暂无公告" />
        </div>
      </section>

      <!-- 快速入口 -->
      <section class="section">
        <h2 class="section-title">
          <el-icon class="title-icon"><Grid /></el-icon>
          快速入口
        </h2>
        <div class="quick-links">
          <div class="quick-link-card card" @click="$router.push('/about')">
            <el-icon class="ql-icon"><School /></el-icon>
            <span class="ql-label">学院概况</span>
          </div>
          <div class="quick-link-card card" @click="$router.push('/faculty')">
            <el-icon class="ql-icon"><UserFilled /></el-icon>
            <span class="ql-label">师资队伍</span>
          </div>
          <div class="quick-link-card card" @click="$router.push('/news')">
            <el-icon class="ql-icon"><List /></el-icon>
            <span class="ql-label">通知公告</span>
          </div>
          <div class="quick-link-card card" @click="$router.push('/contact')">
            <el-icon class="ql-icon"><Phone /></el-icon>
            <span class="ql-label">联系我们</span>
          </div>
        </div>
      </section>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import newsApi from '../api/news'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'
import Banner from '../components/Banner.vue'

const router = useRouter()
const latestNews = ref([])
const latestNotices = ref([])

// 格式化日期
function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
}

// 标签类型映射
function tagType(category) {
  const map = { '通知公告': 'warning', '新闻动态': 'primary', '学术活动': 'success', '综合': 'info' }
  return map[category] || 'info'
}

onMounted(async () => {
  try {
    // 获取最新新闻
    const newsRes = await newsApi.getLatest(5)
    latestNews.value = newsRes.data || newsRes.list || newsRes.records || []
  } catch (e) {
    console.error('获取最新新闻失败', e)
  }

  try {
    // 获取通知公告（筛选类别）
    const noticeRes = await newsApi.getList({ page: 1, pageSize: 5, category: '通知公告' })
    const noticeData = noticeRes.data || noticeRes
    latestNotices.value = noticeData.list || noticeData.records || []
  } catch (e) {
    console.error('获取通知公告失败', e)
  }
})
</script>

<style scoped>
.home-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.section {
  margin-bottom: 40px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

/* 新闻列表 */
.news-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.news-item {
  cursor: pointer;
  padding: 20px;
  transition: all 0.3s ease;
}

.news-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.news-meta {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.news-date {
  font-size: 13px;
  color: #909399;
}

.news-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 6px;
  transition: color 0.2s;
}

.news-item:hover .news-title {
  color: #1a73e8;
}

.news-summary {
  font-size: 14px;
  color: #909399;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* 通知公告 */
.notice-list {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  overflow: hidden;
}

.notice-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 20px;
  cursor: pointer;
  transition: background 0.2s;
  border-bottom: 1px solid #f0f0f0;
}

.notice-item:last-child {
  border-bottom: none;
}

.notice-item:hover {
  background: #f0f4ff;
}

.notice-icon {
  color: #1a73e8;
  font-size: 16px;
  flex-shrink: 0;
}

.notice-title {
  flex: 1;
  font-size: 14px;
  color: #303133;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.notice-date {
  font-size: 13px;
  color: #909399;
  flex-shrink: 0;
}

/* 快速入口 */
.quick-links {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.quick-link-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 12px;
  padding: 32px 20px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.quick-link-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
}

.ql-icon {
  font-size: 36px;
  color: #1a73e8;
}

.ql-label {
  font-size: 15px;
  font-weight: 500;
  color: #303133;
}
</style>

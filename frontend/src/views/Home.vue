<template>
  <div class="home-page">
    <NavBar />
    <Banner />

    <div class="page-container">
      <!-- ========== 最新新闻 ========== -->
      <section class="section fade-in">
        <div class="section-header">
          <div class="header-left">
            <div class="title-deco-line"></div>
            <h2 class="section-title">最新新闻</h2>
          </div>
          <el-button text type="primary" @click="$router.push('/news')">
            查看全部 <el-icon><ArrowRight /></el-icon>
          </el-button>
        </div>
        <div class="news-grid">
          <div
            v-for="(item, idx) in latestNews"
            :key="item.id"
            class="news-card slide-up"
            :class="[`delay-${idx + 1}`]"
            @click="$router.push(`/news/${item.id}`)"
          >
            <div class="news-card-left">
              <div class="news-date-box">
                <span class="date-day">{{ formatDay(item.createTime || item.createdAt) }}</span>
                <span class="date-month">{{ formatMonth(item.createTime || item.createdAt) }}</span>
              </div>
              <el-tag size="small" :type="tagType(item.category)" effect="plain">
                {{ item.category || '综合' }}
              </el-tag>
            </div>
            <div class="news-card-right">
              <h3 class="news-title">{{ item.title }}</h3>
              <p class="news-summary">{{ item.summary || item.content?.slice(0, 120) || '' }}</p>
            </div>
          </div>
          <el-empty v-if="!latestNews.length" description="暂无新闻" />
        </div>
      </section>

      <!-- ========== 通知公告 (分隔) ========== -->
      <section class="section fade-in delay-2">
        <div class="section-header">
          <div class="header-left">
            <div class="title-deco-line"></div>
            <h2 class="section-title">通知公告</h2>
          </div>
          <el-button text type="primary" @click="$router.push('/news')">
            查看全部 <el-icon><ArrowRight /></el-icon>
          </el-button>
        </div>
        <div class="notice-list">
          <div
            v-for="(item, idx) in latestNotices"
            :key="item.id"
            class="notice-item slide-up"
            :class="[`delay-${idx + 1}`]"
            @click="$router.push(`/news/${item.id}`)"
          >
            <div class="notice-left-line"></div>
            <el-icon class="notice-icon"><Document /></el-icon>
            <span class="notice-title-text">{{ item.title }}</span>
            <span class="notice-date">{{ formatDate(item.createTime || item.createdAt) }}</span>
          </div>
          <el-empty v-if="!latestNotices.length" description="暂无公告" />
        </div>
      </section>

      <!-- ========== 快速入口 ========== -->
      <section class="section fade-in delay-4">
        <div class="section-header">
          <div class="header-left">
            <div class="title-deco-line"></div>
            <h2 class="section-title">快速入口</h2>
          </div>
        </div>
        <div class="quick-grid">
          <div
            v-for="(link, idx) in quickLinks"
            :key="idx"
            class="quick-card slide-up"
            :class="[`delay-${idx + 1}`]"
            :style="{ '--card-bg': link.bg }"
            @click="$router.push(link.path)"
          >
            <div class="quick-icon-wrap">
              <el-icon class="quick-icon"><component :is="link.icon" /></el-icon>
            </div>
            <span class="quick-label">{{ link.label }}</span>
            <span class="quick-hint">{{ link.hint }}</span>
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
import {
  ArrowRight, Document, School, UserFilled, List, Phone
} from '@element-plus/icons-vue'
import newsApi from '../api/news'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'
import Banner from '../components/Banner.vue'

const router = useRouter()
const latestNews = ref([])
const latestNotices = ref([])

// 快速入口数据
const quickLinks = [
  { label: '学院概况', icon: School, path: '/about', hint: '了解理院', bg: 'linear-gradient(135deg, #1a73e8, #4a9eff)' },
  { label: '师资队伍', icon: UserFilled, path: '/faculty', hint: '名师风采', bg: 'linear-gradient(135deg, #34a853, #66bb6a)' },
  { label: '通知公告', icon: List, path: '/news', hint: '最新动态', bg: 'linear-gradient(135deg, #d4a843, #f5c542)' },
  { label: '联系我们', icon: Phone, path: '/contact', hint: '沟通桥梁', bg: 'linear-gradient(135deg, #ea4335, #f06292)' },
]

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
}

function formatDay(dateStr) {
  if (!dateStr) return ''
  return String(new Date(dateStr).getDate()).padStart(2, '0')
}

function formatMonth(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  const months = ['Jan','Feb','Mar','Apr','May','Jun','Jul','Aug','Sep','Oct','Nov','Dec']
  return months[d.getMonth()]
}

function tagType(category) {
  const map = { '通知公告': 'warning', '新闻动态': 'primary', '学术活动': 'success', '综合': 'info' }
  return map[category] || 'info'
}

onMounted(async () => {
  try {
    const newsRes = await newsApi.getLatest(5)
    latestNews.value = newsRes.data || newsRes.list || newsRes.records || []
  } catch (e) {
    console.error('获取最新新闻失败', e)
  }

  try {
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

/* ======== Section 通用 ======== */
.section {
  margin-bottom: 64px;
}

.section:last-of-type {
  margin-bottom: 0;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 14px;
}

/* 标题装饰竖线 */
.title-deco-line {
  width: 4px;
  height: 24px;
  background: linear-gradient(to bottom, var(--primary), var(--accent-gold));
  border-radius: 4px;
  flex-shrink: 0;
}

.section-title {
  font-family: var(--font-display);
  font-size: var(--text-xl);
  font-weight: 600;
  color: var(--text-primary);
}

/* ============================================================
   最新新闻 — 卡片式
   ============================================================ */
.news-grid {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.news-card {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 20px 24px;
  background: var(--bg-white);
  border-radius: 12px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  cursor: pointer;
  transition: transform var(--transition-base), box-shadow var(--transition-base);
}

.news-card:hover {
  transform: translateY(-3px);
  box-shadow: var(--shadow-md);
}

.news-card-left {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
  flex-shrink: 0;
  min-width: 64px;
}

.news-date-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  line-height: 1.2;
}

.date-day {
  font-family: var(--font-body);
  font-size: 26px;
  font-weight: 700;
  color: var(--primary);
}

.date-month {
  font-family: var(--font-body);
  font-size: 11px;
  font-weight: 500;
  color: var(--text-muted);
  text-transform: uppercase;
  letter-spacing: 1px;
}

.news-card-right {
  flex: 1;
  min-width: 0;
}

.news-title {
  font-family: var(--font-display);
  font-size: var(--text-md);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 4px;
  transition: color var(--transition-fast);
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.news-card:hover .news-title {
  color: var(--primary);
}

.news-summary {
  font-size: var(--text-sm);
  color: var(--text-secondary);
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* ============================================================
   通知公告 — 简约列表式
   ============================================================ */
.notice-list {
  background: var(--bg-white);
  border-radius: 12px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  overflow: hidden;
}

.notice-item {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px 24px;
  cursor: pointer;
  transition: background var(--transition-fast);
  border-bottom: 1px solid var(--border-light);
  position: relative;
}

.notice-item:last-child {
  border-bottom: none;
}

.notice-item:hover {
  background: var(--primary-light);
}

/* 左侧竖线指示 */
.notice-left-line {
  width: 3px;
  height: 18px;
  background: var(--primary);
  border-radius: 4px;
  flex-shrink: 0;
  opacity: 0.6;
}

.notice-icon {
  color: var(--primary);
  font-size: 16px;
  flex-shrink: 0;
}

.notice-title-text {
  flex: 1;
  font-size: var(--text-base);
  color: var(--text-primary);
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.notice-date {
  font-size: var(--text-sm);
  color: var(--text-muted);
  flex-shrink: 0;
}

/* ============================================================
   快速入口 — 渐变色图标卡片
   ============================================================ */
.quick-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.quick-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 10px;
  padding: 36px 20px 32px;
  border-radius: 16px;
  cursor: pointer;
  background: var(--card-bg, var(--primary));
  transition: transform var(--transition-spring), box-shadow var(--transition-base);
  position: relative;
  overflow: hidden;
}

.quick-card::before {
  content: '';
  position: absolute;
  inset: 0;
  background: radial-gradient(circle at 20% 20%, rgba(255,255,255,0.20), transparent 60%);
  pointer-events: none;
}

.quick-card:hover {
  transform: translateY(-6px);
  box-shadow: var(--shadow-xl);
}

.quick-icon-wrap {
  width: 56px;
  height: 56px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.20);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  z-index: 1;
}

.quick-icon {
  font-size: 28px;
  color: #fff;
}

.quick-label {
  font-size: var(--text-md);
  font-weight: 600;
  color: #fff;
  position: relative;
  z-index: 1;
}

.quick-hint {
  font-size: var(--text-xs);
  color: rgba(255, 255, 255, 0.75);
  letter-spacing: 1px;
  position: relative;
  z-index: 1;
}

/* ============================================================
   响应式
   ============================================================ */
@media (max-width: 768px) {
  .section {
    margin-bottom: 48px;
  }
  .quick-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .news-card {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  .news-card-left {
    flex-direction: row;
    min-width: auto;
    gap: 12px;
  }
  .date-day {
    font-size: 22px;
  }
}
</style>

<template>
  <div class="news-page">
    <NavBar />

    <div class="page-container">
      <!-- 页面标题 -->
      <h1 class="page-title">通知公告</h1>

      <!-- 筛选与搜索栏 -->
      <div class="filter-search-bar fade-in">
        <div class="filter-tabs">
          <button
            v-for="cat in categories"
            :key="cat.value"
            class="filter-btn"
            :class="{ active: category === cat.value }"
            @click="handleCategoryChange(cat.value)"
          >
            {{ cat.label }}
          </button>
        </div>
        <div class="search-area">
          <el-select
            v-model="categorySelect"
            placeholder="分类筛选"
            size="default"
            clearable
            @change="handleCategoryChange"
            class="category-select"
          >
            <el-option label="全部" value="" />
            <el-option label="新闻动态" value="新闻动态" />
            <el-option label="通知公告" value="通知公告" />
            <el-option label="学术活动" value="学术活动" />
          </el-select>
          <el-input
            v-model="keyword"
            placeholder="搜索标题..."
            :prefix-icon="Search"
            clearable
            class="search-input"
            @keyup.enter="handleSearch"
            @clear="handleSearch"
          />
          <el-button type="primary" :icon="Search" @click="handleSearch">搜索</el-button>
        </div>
      </div>

      <!-- 新闻列表 - 时间线风格 -->
      <div class="news-timeline" v-loading="loading">
        <div
          v-for="(item, index) in newsList"
          :key="item.id"
          class="timeline-item"
          :class="['fade-in', getDelayClass(index)]"
          @click="$router.push(`/news/${item.id}`)"
        >
          <!-- 左侧日期竖排 -->
          <div class="timeline-left">
            <div class="timeline-date-box">
              <span class="date-day">{{ getDay(item.createTime || item.createdAt) }}</span>
              <span class="date-month-year">{{ getMonthYear(item.createTime || item.createdAt) }}</span>
            </div>
            <div class="timeline-dot"></div>
            <div class="timeline-line"></div>
          </div>

          <!-- 右侧内容卡片 -->
          <div class="timeline-card card">
            <div class="card-top">
              <el-tag
                :type="tagType(item.category)"
                size="small"
                effect="plain"
              >
                {{ item.category || '综合' }}
              </el-tag>
            </div>
            <h3 class="card-title-text">{{ item.title }}</h3>
            <p class="card-summary">{{ item.summary || stripHtml(item.content).slice(0, 150) || '' }}</p>
            <div class="card-footer">
              <span class="card-read-more">阅读更多</span>
              <el-icon><ArrowRight /></el-icon>
            </div>
          </div>
        </div>

        <el-empty v-if="!newsList.length && !loading" description="暂无新闻" />
      </div>

      <!-- 分页 -->
      <div class="pagination-wrapper" v-if="total > 0">
        <el-pagination
          v-model:current-page="currentPage"
          :page-size="pageSize"
          :total="total"
          :pager-count="7"
          background
          layout="prev, pager, next, total"
          @current-change="handlePageChange"
        />
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search, ArrowRight } from '@element-plus/icons-vue'
import newsApi from '../api/news'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'

const newsList = ref([])
const loading = ref(true)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const category = ref('')
const categorySelect = ref('')
const keyword = ref('')

const categories = [
  { label: '全部', value: '' },
  { label: '新闻动态', value: '新闻动态' },
  { label: '通知公告', value: '通知公告' },
  { label: '学术活动', value: '学术活动' }
]

function getDelayClass(index) {
  const d = (index % 8) + 1
  return `delay-${d}`
}

function getDay(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return String(d.getDate()).padStart(2, '0')
}

function getMonthYear(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  const months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec']
  return `${months[d.getMonth()]} / ${d.getFullYear()}`
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
}

function stripHtml(html) {
  if (!html) return ''
  const div = document.createElement('div')
  div.innerHTML = html
  return div.textContent || div.innerText || ''
}

function tagType(cat) {
  const map = { '通知公告': 'warning', '新闻动态': 'primary', '学术活动': 'success', '综合': 'info' }
  return map[cat] || 'info'
}

async function fetchData() {
  loading.value = true
  try {
    const params = { page: currentPage.value, pageSize: pageSize.value }
    if (category.value) {
      params.category = category.value
    }
    if (keyword.value) {
      params.keyword = keyword.value
    }
    const res = await newsApi.getList(params)
    if (Array.isArray(res)) {
      newsList.value = res
      total.value = res.length
    } else {
      newsList.value = res.records || res.data || []
      total.value = res.total || res.count || newsList.value.length
    }
  } catch (e) {
    console.error('获取新闻列表失败', e)
  } finally {
    loading.value = false
  }
}

function handleCategoryChange(val) {
  category.value = val
  categorySelect.value = val
  currentPage.value = 1
  fetchData()
}

function handleSearch() {
  currentPage.value = 1
  fetchData()
}

function handlePageChange(page) {
  currentPage.value = page
  fetchData()
}

onMounted(fetchData)
</script>

<style scoped>
.news-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

/* ========== 筛选与搜索栏 ========== */
.filter-search-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 32px;
  flex-wrap: wrap;
  gap: 16px;
}

.filter-tabs {
  display: flex;
  gap: 4px;
  background: var(--bg-white);
  padding: 4px;
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
}

.filter-btn {
  padding: 8px 20px;
  border: none;
  background: transparent;
  border-radius: var(--radius-sm);
  font-size: var(--text-sm);
  font-weight: 500;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);
  font-family: var(--font-body);
  letter-spacing: 0.3px;
}

.filter-btn:hover {
  color: var(--primary);
  background: var(--primary-light);
}

.filter-btn.active {
  color: #fff;
  background: var(--primary);
  box-shadow: 0 2px 8px rgba(26, 115, 232, 0.25);
}

.search-area {
  display: flex;
  align-items: center;
  gap: 8px;
}

.category-select {
  width: 130px;
}

.search-input {
  width: 220px;
}

/* ========== 时间线列表 ========== */
.news-timeline {
  min-height: 300px;
}

.timeline-item {
  display: flex;
  gap: 0;
  cursor: pointer;
  margin-bottom: 0;
  position: relative;
}

/* ---- 左侧日期 ---- */
.timeline-left {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 100px;
  flex-shrink: 0;
  position: relative;
  padding-top: 8px;
}

.timeline-date-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  background: var(--bg-white);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 8px 12px;
  min-width: 72px;
  transition: all var(--transition-base);
  position: relative;
  z-index: 2;
}

.timeline-item:hover .timeline-date-box {
  border-color: var(--primary);
  background: var(--primary-light);
}

.date-day {
  font-size: 24px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.2;
  font-family: var(--font-display);
}

.timeline-item:hover .date-day {
  color: var(--primary);
}

.date-month-year {
  font-size: 11px;
  color: var(--text-muted);
  line-height: 1.3;
  margin-top: 2px;
  letter-spacing: 0.5px;
  white-space: nowrap;
}

/* ---- 中间连接线 + 圆点 ---- */
.timeline-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: var(--primary-light);
  border: 2.5px solid var(--primary);
  position: absolute;
  left: 88px;
  top: 42px;
  z-index: 2;
  transition: all var(--transition-base);
}

.timeline-item:hover .timeline-dot {
  background: var(--primary);
  box-shadow: 0 0 0 4px rgba(26, 115, 232, 0.15);
}

.timeline-line {
  position: absolute;
  left: 93px;
  top: 56px;
  bottom: -8px;
  width: 2px;
  background: var(--border-color);
  z-index: 1;
}

.timeline-item:last-child .timeline-line {
  display: none;
}

/* ---- 右侧卡片 ---- */
.timeline-card {
  flex: 1;
  margin-left: 20px;
  margin-bottom: 24px;
  padding: 20px 24px;
  border-radius: var(--radius-md);
  background: var(--bg-white);
  border: 1px solid var(--border-light);
  box-shadow: var(--shadow-sm);
  transition: all var(--transition-base);
  position: relative;
  overflow: hidden;
}

.timeline-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 3px;
  height: 0;
  background: var(--primary);
  transition: height var(--transition-base);
  border-radius: 0 0 3px 3px;
}

.timeline-item:hover .timeline-card {
  transform: translateY(-4px);
  box-shadow: var(--shadow-lg);
  border-color: rgba(26, 115, 232, 0.15);
}

.timeline-item:hover .timeline-card::before {
  height: 100%;
}

.card-top {
  margin-bottom: 10px;
}

.card-title-text {
  font-family: var(--font-display);
  font-size: var(--text-md);
  font-weight: 600;
  color: var(--text-primary);
  line-height: 1.5;
  margin-bottom: 8px;
  transition: color var(--transition-fast);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.timeline-item:hover .card-title-text {
  color: var(--primary);
}

.card-summary {
  font-size: var(--text-sm);
  color: var(--text-secondary);
  line-height: 1.6;
  margin-bottom: 12px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.card-footer {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: var(--text-sm);
  font-weight: 500;
  color: var(--primary);
  opacity: 0;
  transform: translateX(-8px);
  transition: all var(--transition-base);
}

.timeline-item:hover .card-footer {
  opacity: 1;
  transform: translateX(0);
}

.card-read-more {
  font-size: 13px;
}

/* ========== 分页 ========== */
.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 40px;
  padding-top: 24px;
  border-top: 1px solid var(--border-light);
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .filter-search-bar {
    flex-direction: column;
    align-items: stretch;
  }

  .filter-tabs {
    overflow-x: auto;
    -webkit-overflow-scrolling: touch;
  }

  .filter-btn {
    padding: 6px 14px;
    font-size: 13px;
    white-space: nowrap;
  }

  .search-area {
    flex-wrap: wrap;
  }

  .search-input {
    flex: 1;
    min-width: 140px;
  }

  .timeline-left {
    width: 70px;
  }

  .timeline-date-box {
    min-width: 56px;
    padding: 6px 8px;
  }

  .date-day {
    font-size: 18px;
  }

  .date-month-year {
    font-size: 10px;
  }

  .timeline-dot {
    left: 58px;
    width: 10px;
    height: 10px;
  }

  .timeline-line {
    left: 63px;
  }

  .timeline-card {
    margin-left: 12px;
    padding: 16px;
  }
}

@media (max-width: 480px) {
  .timeline-left {
    width: 60px;
  }

  .timeline-date-box {
    min-width: 48px;
    padding: 4px 6px;
  }

  .date-day {
    font-size: 16px;
  }

  .timeline-dot {
    left: 48px;
    width: 8px;
    height: 8px;
    top: 38px;
  }

  .timeline-line {
    left: 52px;
  }
}
</style>

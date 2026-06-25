<template>
  <div class="news-page">
    <NavBar />

    <div class="page-container">
      <h1 class="page-title">通知公告</h1>

      <!-- 分类筛选 -->
      <div class="filter-bar">
        <el-radio-group v-model="category" @change="handleCategoryChange">
          <el-radio-button label="">全部</el-radio-button>
          <el-radio-button label="新闻动态">新闻动态</el-radio-button>
          <el-radio-button label="通知公告">通知公告</el-radio-button>
          <el-radio-button label="学术活动">学术活动</el-radio-button>
        </el-radio-group>
      </div>

      <!-- 新闻列表 -->
      <div class="news-list" v-loading="loading">
        <div
          v-for="item in newsList"
          :key="item.id"
          class="news-item card"
          @click="$router.push(`/news/${item.id}`)"
        >
          <div class="news-meta">
            <el-tag size="small" :type="tagType(item.category)">{{ item.category || '综合' }}</el-tag>
            <span class="news-date">{{ formatDate(item.createTime || item.createdAt) }}</span>
          </div>
          <h3 class="news-title">{{ item.title }}</h3>
          <p class="news-summary">{{ item.summary || item.content?.slice(0, 150) || '' }}</p>
        </div>
        <el-empty v-if="!newsList.length && !loading" description="暂无新闻" />
      </div>

      <!-- 分页 -->
      <div class="pagination-wrapper" v-if="total > 0">
        <el-pagination
          v-model:current-page="currentPage"
          :page-size="pageSize"
          :total="total"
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
import newsApi from '../api/news'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'

const newsList = ref([])
const loading = ref(true)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const category = ref('')

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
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
    const res = await newsApi.getList(params)
    // 兼容不同后端返回格式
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

function handleCategoryChange() {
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

.filter-bar {
  margin-bottom: 24px;
}

.news-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
  min-height: 200px;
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

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 32px;
}
</style>

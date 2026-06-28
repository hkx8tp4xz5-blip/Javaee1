<template>
  <div class="news-manage fade-in">
    <!-- 标题与操作栏 -->
    <div class="manage-header">
      <h2>新闻管理</h2>
      <el-button type="primary" @click="openDialog()">
        <el-icon><Plus /></el-icon>
        新增新闻
      </el-button>
    </div>

    <!-- 筛选栏 -->
    <div class="manage-filter">
      <el-select v-model="filterCategory" placeholder="分类筛选" clearable size="default" @change="handleFilter">
        <el-option label="全部" value="" />
        <el-option label="新闻动态" value="新闻动态" />
        <el-option label="通知公告" value="通知公告" />
        <el-option label="学术活动" value="学术活动" />
        <el-option label="综合" value="综合" />
      </el-select>
      <el-input
        v-model="keyword"
        placeholder="搜索标题..."
        :prefix-icon="Search"
        clearable
        size="default"
        style="width: 240px"
        @keyup.enter="handleFilter"
        @clear="handleFilter"
      />
      <el-button :icon="Search" @click="handleFilter">搜索</el-button>
    </div>

    <!-- 表格 -->
    <el-table
      :data="newsList"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
      class="manage-table"
    >
      <el-table-column type="index" label="#" width="50" align="center" />
      <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
      <el-table-column prop="category" label="分类" width="120" align="center">
        <template #default="{ row }">
          <el-tag :type="tagType(row.category)" size="small" effect="plain">
            {{ row.category || '综合' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="发布时间" width="180" align="center">
        <template #default="{ row }">
          {{ formatDate(row.createTime || row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" align="center" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link size="small" @click="openDialog(row)">
            <el-icon><Edit /></el-icon> 编辑
          </el-button>
          <el-button type="danger" link size="small" @click="handleDelete(row)">
            <el-icon><Delete /></el-icon> 删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-wrapper">
      <el-pagination
        v-model:current-page="currentPage"
        :page-size="pageSize"
        :total="total"
        background
        layout="prev, pager, next, total, jumper"
        @current-change="fetchData"
      />
    </div>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑新闻' : '新增新闻'"
      width="700px"
      :close-on-click-modal="false"
      class="manage-dialog"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="80px"
        label-position="top"
      >
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入新闻标题" />
        </el-form-item>

        <el-form-item label="分类" prop="category">
          <el-select v-model="form.category" placeholder="请选择分类" style="width: 100%">
            <el-option label="新闻动态" value="新闻动态" />
            <el-option label="通知公告" value="通知公告" />
            <el-option label="学术活动" value="学术活动" />
            <el-option label="综合" value="综合" />
          </el-select>
        </el-form-item>

        <el-form-item label="摘要" prop="summary">
          <el-input
            v-model="form.summary"
            type="textarea"
            :rows="3"
            placeholder="请输入新闻摘要"
          />
        </el-form-item>

        <el-form-item label="正文内容" prop="content">
          <el-input
            v-model="form.content"
            type="textarea"
            :rows="10"
            placeholder="请输入新闻正文（支持HTML）"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit">
          {{ submitting ? '提交中...' : '确定' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import newsApi from '../../api/news'

const newsList = ref([])
const loading = ref(true)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const filterCategory = ref('')
const keyword = ref('')

// 对话框状态
const dialogVisible = ref(false)
const isEdit = ref(false)
const editingId = ref(null)
const submitting = ref(false)
const formRef = ref(null)

const form = ref({
  title: '',
  summary: '',
  content: '',
  category: '综合'
})

const rules = {
  title: [{ required: true, message: '请输入新闻标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入正文内容', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }]
}

function tagType(category) {
  const map = { '通知公告': 'warning', '新闻动态': 'primary', '学术活动': 'success', '综合': 'info' }
  return map[category] || 'info'
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')} ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}`
}

function handleFilter() {
  currentPage.value = 1
  fetchData()
}

async function fetchData() {
  loading.value = true
  try {
    const params = { page: currentPage.value, pageSize: pageSize.value }
    if (filterCategory.value) params.category = filterCategory.value
    if (keyword.value) params.keyword = keyword.value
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

function openDialog(row) {
  if (row) {
    isEdit.value = true
    editingId.value = row.id
    form.value = {
      title: row.title || '',
      summary: row.summary || '',
      content: row.content || '',
      category: row.category || '综合'
    }
  } else {
    isEdit.value = false
    editingId.value = null
    form.value = { title: '', summary: '', content: '', category: '综合' }
  }
  dialogVisible.value = true
}

async function handleSubmit() {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    submitting.value = true
    try {
      if (isEdit.value && editingId.value) {
        await newsApi.update(editingId.value, form.value)
        ElMessage.success('新闻更新成功')
      } else {
        await newsApi.create(form.value)
        ElMessage.success('新闻创建成功')
      }
      dialogVisible.value = false
      fetchData()
    } catch (e) {
      console.error('提交失败', e)
    } finally {
      submitting.value = false
    }
  })
}

function handleDelete(row) {
  ElMessageBox.confirm(
    `确定要删除新闻"${row.title}"吗？`,
    '删除确认',
    { confirmButtonText: '确定删除', cancelButtonText: '取消', type: 'warning' }
  ).then(async () => {
    try {
      await newsApi.delete(row.id)
      ElMessage.success('删除成功')
      fetchData()
    } catch (e) {
      console.error('删除失败', e)
    }
  }).catch(() => {})
}

onMounted(fetchData)
</script>

<style scoped>
.news-manage {
  animation: fade-in 0.5s ease forwards;
}

.manage-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.manage-header h2 {
  font-family: var(--font-display);
  font-size: 22px;
  font-weight: 700;
  color: var(--text-primary);
}

.manage-filter {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

/* ========== 表格美化 ========== */
.manage-table {
  border-radius: var(--radius-sm);
  overflow: hidden;
}

.manage-table :deep(.el-table__header th) {
  background: linear-gradient(135deg, #0a2a5c 0%, #0d47a1 100%) !important;
  color: #ffffff !important;
  font-weight: 600 !important;
  font-size: var(--text-sm) !important;
  letter-spacing: 0.5px;
  border: none !important;
}

.manage-table :deep(.el-table__header th .cell) {
  color: #ffffff !important;
}

.manage-table :deep(.el-table__row) {
  transition: background var(--transition-fast);
}

.manage-table :deep(.el-table__row:hover > td) {
  background-color: var(--primary-light) !important;
}

.manage-table :deep(.el-table__body tr.el-table__row--striped td) {
  background: #fafbfc;
}

/* ========== 分页 ========== */
.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 24px;
  padding-top: 20px;
  border-top: 1px solid var(--border-light);
}

/* ========== 对话框美化 ========== */
.manage-dialog :deep(.el-dialog__header) {
  background: linear-gradient(135deg, var(--primary-light), #fff);
  border-radius: var(--radius-lg) var(--radius-lg) 0 0;
}

.manage-dialog :deep(.el-dialog__title) {
  font-family: var(--font-display);
  font-weight: 600;
  color: var(--text-primary);
}

@media (max-width: 768px) {
  .manage-filter {
    flex-direction: column;
    align-items: stretch;
  }

  .manage-filter .el-input {
    width: 100% !important;
  }

  .manage-filter .el-select {
    width: 100%;
  }
}
</style>

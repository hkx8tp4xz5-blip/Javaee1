<template>
  <div class="teacher-manage fade-in">
    <div class="manage-header">
      <h2>教师管理</h2>
      <el-button type="primary" @click="openDialog()">
        <el-icon><Plus /></el-icon>
        新增教师
      </el-button>
    </div>

    <el-table
      :data="teacherList"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
      class="manage-table"
    >
      <el-table-column type="index" label="#" width="50" align="center" />
      <el-table-column label="姓名" width="140">
        <template #default="{ row }">
          <div class="name-cell">
            <div class="name-avatar" :style="{ background: avatarColor(row.name) }">
              {{ row.name?.charAt(0) || '?' }}
            </div>
            <span>{{ row.name }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="title" label="职称" width="150" align="center" />
      <el-table-column prop="introduction" label="简介" min-width="280" show-overflow-tooltip />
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

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑教师' : '新增教师'"
      width="600px"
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
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入教师姓名" />
        </el-form-item>

        <el-form-item label="职称" prop="title">
          <el-input v-model="form.title" placeholder="请输入职称，如：教授、副教授" />
        </el-form-item>

        <el-form-item label="头像URL" prop="avatar">
          <el-input v-model="form.avatar" placeholder="请输入头像图片链接（可选）" />
        </el-form-item>

        <el-form-item label="简介" prop="introduction">
          <el-input
            v-model="form.introduction"
            type="textarea"
            :rows="4"
            placeholder="请输入教师简介"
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
import teacherApi from '../../api/teacher'

const teacherList = ref([])
const loading = ref(true)
const dialogVisible = ref(false)
const isEdit = ref(false)
const editingId = ref(null)
const submitting = ref(false)
const formRef = ref(null)

const form = ref({
  name: '',
  title: '',
  avatar: '',
  introduction: ''
})

const rules = {
  name: [{ required: true, message: '请输入教师姓名', trigger: 'blur' }]
}

function avatarColor(name) {
  const colors = ['#1a73e8', '#34a853', '#ea4335', '#fbbc04', '#9c27b0', '#00bcd4', '#ff5722', '#607d8b']
  if (!name) return colors[0]
  let hash = 0
  for (let i = 0; i < name.length; i++) {
    hash = name.charCodeAt(i) + ((hash << 5) - hash)
  }
  return colors[Math.abs(hash) % colors.length]
}

async function fetchData() {
  loading.value = true
  try {
    const res = await teacherApi.getList()
    teacherList.value = Array.isArray(res) ? res : res.records || res.data || []
  } catch (e) {
    console.error('获取教师列表失败', e)
  } finally {
    loading.value = false
  }
}

function openDialog(row) {
  if (row) {
    isEdit.value = true
    editingId.value = row.id
    form.value = {
      name: row.name || '',
      title: row.title || '',
      avatar: row.avatar || '',
      introduction: row.introduction || ''
    }
  } else {
    isEdit.value = false
    editingId.value = null
    form.value = { name: '', title: '', avatar: '', introduction: '' }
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
        await teacherApi.update(editingId.value, form.value)
        ElMessage.success('教师信息更新成功')
      } else {
        await teacherApi.create(form.value)
        ElMessage.success('教师添加成功')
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
    `确定要删除教师"${row.name}"的信息吗？`,
    '删除确认',
    { confirmButtonText: '确定删除', cancelButtonText: '取消', type: 'warning' }
  ).then(async () => {
    try {
      await teacherApi.delete(row.id)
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
.teacher-manage {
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

.name-cell {
  display: flex;
  align-items: center;
  gap: 10px;
}

.name-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 13px;
  font-weight: 600;
  flex-shrink: 0;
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
</style>

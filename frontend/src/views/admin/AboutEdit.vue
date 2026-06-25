<template>
  <div class="about-edit">
    <div class="manage-header">
      <h2>学院简介编辑</h2>
      <el-button type="primary" :loading="saving" @click="handleSave">
        <el-icon><Check /></el-icon>
        {{ saving ? '保存中...' : '保存' }}
      </el-button>
    </div>

    <div class="card editor-wrapper">
      <div class="edit-hint">
        <el-alert
          title="支持HTML格式编辑，您可以直接输入富文本内容。建议使用 h1-h3 作为标题标签，p 标签作为段落标签。"
          type="info"
          show-icon
          :closable="false"
        />
      </div>

      <div v-loading="loading" class="editor-content">
        <el-input
          v-model="content"
          type="textarea"
          :rows="20"
          placeholder="请输入学院简介内容（支持HTML）"
          resize="vertical"
        />
      </div>

      <div class="preview-section">
        <h3 class="preview-title">预览</h3>
        <div class="preview-content" v-if="content" v-html="content"></div>
        <el-empty v-else description="暂无内容" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import aboutApi from '../../api/about'

const content = ref('')
const loading = ref(true)
const saving = ref(false)

async function fetchAbout() {
  loading.value = true
  try {
    const res = await aboutApi.get()
    content.value = res.content || res.data?.content || ''
  } catch (e) {
    console.error('获取学院简介失败', e)
  } finally {
    loading.value = false
  }
}

async function handleSave() {
  saving.value = true
  try {
    await aboutApi.update({ content: content.value })
    ElMessage.success('学院简介已保存')
  } catch (e) {
    console.error('保存失败', e)
  } finally {
    saving.value = false
  }
}

onMounted(fetchAbout)
</script>

<style scoped>
.manage-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.manage-header h2 {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

.editor-wrapper {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.edit-hint {
  margin-bottom: 8px;
}

.editor-content {
  min-height: 200px;
}

.preview-section {
  border-top: 1px solid #e4e7ed;
  padding-top: 20px;
}

.preview-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 16px;
}

:deep(.preview-content) {
  font-size: 15px;
  line-height: 1.8;
  color: #303133;
  padding: 20px;
  background: #f9f9f9;
  border-radius: 8px;
}

:deep(.preview-content h1),
:deep(.preview-content h2),
:deep(.preview-content h3) {
  margin: 20px 0 12px;
  color: #1a73e8;
}

:deep(.preview-content p) {
  margin-bottom: 12px;
  text-indent: 2em;
}

:deep(.preview-content img) {
  max-width: 100%;
  border-radius: 8px;
  margin: 16px 0;
}
</style>

<template>
  <div class="about-edit fade-in">
    <div class="manage-header">
      <h2>学院简介编辑</h2>
      <el-button type="primary" :loading="saving" @click="handleSave" size="default">
        <el-icon><Check /></el-icon>
        {{ saving ? '保存中...' : '保存' }}
      </el-button>
    </div>

    <!-- 编辑器说明 -->
    <div class="edit-hint slide-up">
      <el-alert
        title="支持HTML格式编辑，您可以直接输入富文本内容。建议使用 h1-h3 作为标题标签，p 标签作为段落标签。"
        type="info"
        show-icon
        :closable="false"
      />
    </div>

    <div class="editor-grid">
      <!-- 编辑区 -->
      <div class="editor-panel card" v-loading="loading">
        <h3 class="panel-title">编辑器</h3>
        <el-input
          v-model="content"
          type="textarea"
          :rows="24"
          placeholder="请输入学院简介内容（支持HTML）"
          resize="vertical"
          class="editor-textarea"
        />
      </div>

      <!-- 预览区 -->
      <div class="preview-panel card">
        <h3 class="panel-title">实时预览</h3>
        <div class="preview-wrapper">
          <div v-if="content" class="preview-content" v-html="content"></div>
          <el-empty v-else description="暂无内容" />
        </div>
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
.about-edit {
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

.edit-hint {
  margin-bottom: 24px;
}

/* ========== 编辑/预览网格 ========== */
.editor-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
  align-items: start;
}

.editor-panel,
.preview-panel {
  display: flex;
  flex-direction: column;
}

.panel-title {
  font-family: var(--font-display);
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 16px;
  padding-bottom: 10px;
  border-bottom: 2px solid var(--primary-light);
  position: relative;
}

.panel-title::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 32px;
  height: 2px;
  background: var(--primary);
  border-radius: 2px;
}

.editor-textarea {
  font-family: var(--font-mono);
  font-size: 14px;
  line-height: 1.7;
}

.editor-textarea :deep(.el-textarea__inner) {
  min-height: 500px;
  font-family: 'DM Sans', 'SF Mono', 'Fira Code', monospace;
  font-size: 13px;
  line-height: 1.8;
  padding: 16px;
}

/* ========== 预览区 ========== */
.preview-wrapper {
  border: 1px solid var(--border-light);
  border-radius: var(--radius-sm);
  background: #fafbfc;
  padding: 0;
  min-height: 500px;
  max-height: 600px;
  overflow-y: auto;
}

:deep(.preview-content) {
  font-size: 15px;
  line-height: 2;
  color: var(--text-regular);
  padding: 24px 28px;
}

:deep(.preview-content h1),
:deep(.preview-content h2),
:deep(.preview-content h3) {
  font-family: var(--font-display);
  margin: 24px 0 12px;
  color: var(--primary-dark);
  line-height: 1.4;
}

:deep(.preview-content h1) { font-size: 22px; }
:deep(.preview-content h2) { font-size: 19px; }
:deep(.preview-content h3) { font-size: 17px; }

:deep(.preview-content p) {
  margin-bottom: 14px;
  line-height: 2;
  color: var(--text-regular);
}

:deep(.preview-content img) {
  max-width: 100%;
  height: auto;
  border-radius: var(--radius-sm);
  margin: 20px auto;
  display: block;
  box-shadow: var(--shadow-sm);
}

:deep(.preview-content ul),
:deep(.preview-content ol) {
  padding-left: 2em;
  margin-bottom: 14px;
}

:deep(.preview-content li) {
  margin-bottom: 6px;
  line-height: 1.8;
}

:deep(.preview-content blockquote) {
  border-left: 4px solid var(--primary);
  padding: 12px 20px;
  margin: 16px 0;
  background: var(--primary-light);
  border-radius: 0 var(--radius-sm) var(--radius-sm) 0;
}

/* ========== 响应式 ========== */
@media (max-width: 1024px) {
  .editor-grid {
    grid-template-columns: 1fr;
  }

  .preview-wrapper {
    max-height: 400px;
  }

  .editor-textarea :deep(.el-textarea__inner) {
    min-height: 300px;
  }
}
</style>

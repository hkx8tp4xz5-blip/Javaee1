<template>
  <div class="about-page">
    <NavBar />

    <div class="page-container">
      <h1 class="page-title">学院概况</h1>

      <div class="card about-content" v-loading="loading">
        <div v-if="content" class="content-html" v-html="content"></div>
        <el-empty v-else description="暂无可用的学院简介信息" />
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import aboutApi from '../api/about'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'

const content = ref('')
const loading = ref(true)

onMounted(async () => {
  try {
    const res = await aboutApi.get()
    content.value = res.content || res.data?.content || ''
  } catch (e) {
    console.error('获取学院简介失败', e)
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.about-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.about-content {
  min-height: 300px;
  line-height: 1.8;
  font-size: 15px;
  color: #303133;
}

:deep(.content-html h1),
:deep(.content-html h2),
:deep(.content-html h3) {
  margin: 20px 0 12px;
  color: #1a73e8;
}

:deep(.content-html p) {
  margin-bottom: 12px;
  text-indent: 2em;
}

:deep(.content-html img) {
  max-width: 100%;
  border-radius: 8px;
  margin: 16px 0;
}

:deep(.content-html ul),
:deep(.content-html ol) {
  padding-left: 2em;
  margin-bottom: 12px;
}

:deep(.content-html li) {
  margin-bottom: 6px;
}

:deep(.content-html blockquote) {
  border-left: 4px solid #1a73e8;
  padding: 12px 20px;
  margin: 16px 0;
  background: #f0f4ff;
  border-radius: 0 8px 8px 0;
}
</style>

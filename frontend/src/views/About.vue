<template>
  <div class="about-page">
    <NavBar />

    <!-- 顶部Banner -->
    <div class="about-banner">
      <div class="banner-bg"></div>
      <div class="banner-content fade-in">
        <h1 class="banner-title">学院概况</h1>
        <div class="banner-line"></div>
        <p class="banner-subtitle">格物致知，明理笃行</p>
      </div>
    </div>

    <!-- 内容区 -->
    <div class="page-container">
      <div class="about-content-wrapper slide-up" v-loading="loading">
        <div class="about-card">
          <div v-if="content" class="content-html" v-html="content"></div>
          <el-empty v-else description="暂无可用的学院简介信息" />
        </div>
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

/* ========== Banner ========== */
.about-banner {
  position: relative;
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.banner-bg {
  position: absolute;
  inset: 0;
  background: linear-gradient(135deg, var(--primary-deeper, #0a2a5c) 0%, var(--primary-dark) 40%, var(--primary) 100%);
  z-index: 0;
}

.banner-bg::before {
  content: '';
  position: absolute;
  inset: 0;
  background-image:
    radial-gradient(circle at 20% 50%, rgba(255, 255, 255, 0.04) 0%, transparent 50%),
    radial-gradient(circle at 80% 20%, rgba(212, 168, 67, 0.06) 0%, transparent 40%),
    radial-gradient(circle at 50% 80%, rgba(255, 255, 255, 0.03) 0%, transparent 40%);
  z-index: 1;
}

.banner-bg::after {
  content: '';
  position: absolute;
  inset: 0;
  background-image:
    linear-gradient(rgba(255, 255, 255, 0.03) 1px, transparent 1px),
    linear-gradient(90deg, rgba(255, 255, 255, 0.03) 1px, transparent 1px);
  background-size: 60px 60px;
  z-index: 1;
}

.banner-content {
  position: relative;
  z-index: 2;
  text-align: center;
  color: #fff;
}

.banner-title {
  font-family: var(--font-display);
  font-size: 36px;
  font-weight: 700;
  color: #fff;
  letter-spacing: 0.08em;
  margin-bottom: 16px;
}

.banner-line {
  width: 60px;
  height: 3px;
  background: var(--accent-gold);
  margin: 0 auto 16px;
  border-radius: 3px;
}

.banner-subtitle {
  font-size: 16px;
  color: rgba(255, 255, 255, 0.65);
  letter-spacing: 0.15em;
  font-weight: 300;
}

/* ========== 内容区 ========== */
.about-content-wrapper {
  max-width: 780px;
  margin: -60px auto 0;
  position: relative;
  z-index: 3;
  padding-bottom: 48px;
}

.about-card {
  background: var(--bg-white);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
  padding: 48px 52px;
  min-height: 300px;
  line-height: 2;
  font-size: 16px;
  color: var(--text-regular);
  border: 1px solid var(--border-light);
}

/* ========== HTML 内容渲染样式 ========== */
:deep(.content-html h1),
:deep(.content-html h2),
:deep(.content-html h3) {
  font-family: var(--font-display);
  margin: 28px 0 14px;
  color: var(--primary-dark);
  line-height: 1.4;
}

:deep(.content-html h1) { font-size: 22px; }
:deep(.content-html h2) { font-size: 19px; }
:deep(.content-html h3) { font-size: 17px; }

:deep(.content-html p) {
  margin-bottom: 16px;
  line-height: 2;
  color: var(--text-regular);
}

:deep(.content-html img) {
  max-width: 100%;
  height: auto;
  border-radius: var(--radius-md);
  margin: 24px auto;
  display: block;
  box-shadow: var(--shadow-md);
}

:deep(.content-html ul),
:deep(.content-html ol) {
  padding-left: 2em;
  margin-bottom: 16px;
}

:deep(.content-html li) {
  margin-bottom: 8px;
  line-height: 1.8;
}

:deep(.content-html blockquote) {
  border-left: 4px solid var(--primary);
  padding: 16px 24px;
  margin: 20px 0;
  background: var(--primary-light);
  border-radius: 0 var(--radius-sm) var(--radius-sm) 0;
  color: var(--text-regular);
}

:deep(.content-html table) {
  width: 100%;
  border-collapse: collapse;
  margin: 20px 0;
  border-radius: var(--radius-sm);
  overflow: hidden;
}

:deep(.content-html th),
:deep(.content-html td) {
  border: 1px solid var(--border-color);
  padding: 10px 14px;
  text-align: left;
  font-size: 14px;
}

:deep(.content-html th) {
  background: var(--primary-light);
  font-weight: 600;
  color: var(--primary-dark);
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .about-banner {
    height: 220px;
  }

  .banner-title {
    font-size: 28px;
  }

  .about-content-wrapper {
    margin-top: -40px;
    padding: 0 16px 32px;
  }

  .about-card {
    padding: 28px 24px;
    font-size: 15px;
  }
}

@media (max-width: 480px) {
  .about-banner {
    height: 180px;
  }

  .banner-title {
    font-size: 24px;
  }

  .about-card {
    padding: 20px 16px;
  }
}
</style>

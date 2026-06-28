<template>
  <div class="faculty-page">
    <NavBar />

    <div class="page-container">
      <!-- 标题区 -->
      <div class="faculty-header fade-in">
        <h1 class="faculty-title">师资队伍</h1>
        <div class="title-deco"></div>
        <p class="faculty-subtitle">
          学院拥有一支高素质、高水平的师资队伍
          <span class="teacher-count">
            共 <strong>{{ teachers.length }}</strong> 位教师
          </span>
        </p>
      </div>

      <!-- 教师网格 -->
      <div v-loading="loading" class="teacher-grid">
        <TeacherCard
          v-for="(teacher, idx) in teachers"
          :key="teacher.id"
          :teacher="teacher"
          class="slide-up"
          :class="[`delay-${(idx % 8) + 1}`]"
        />
        <el-empty v-if="!teachers.length && !loading" description="暂无教师信息" />
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import teacherApi from '../api/teacher'
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'
import TeacherCard from '../components/TeacherCard.vue'

const teachers = ref([])
const loading = ref(true)

onMounted(async () => {
  try {
    const res = await teacherApi.getList()
    teachers.value = Array.isArray(res) ? res : res.records || res.data || []
  } catch (e) {
    console.error('获取教师列表失败', e)
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.faculty-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

/* ======== 标题区 ======== */
.faculty-header {
  text-align: center;
  margin-bottom: 48px;
}

.faculty-title {
  font-family: var(--font-display);
  font-size: var(--text-3xl);
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 16px;
  letter-spacing: 4px;
}

.title-deco {
  width: 60px;
  height: 3px;
  background: linear-gradient(to right, var(--primary), var(--accent-gold));
  border-radius: 4px;
  margin: 0 auto 16px;
}

.faculty-subtitle {
  font-size: var(--text-base);
  color: var(--text-secondary);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  flex-wrap: wrap;
}

.teacher-count {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 2px 14px;
  background: var(--primary-light);
  border-radius: var(--radius-full);
  color: var(--primary);
  font-size: var(--text-sm);
}

.teacher-count strong {
  font-size: var(--text-md);
  font-weight: 700;
}

/* ======== 教师网格 ======== */
.teacher-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 24px;
}

/* 配合全局动画类，确保卡片先 hidden 再动画进入 */
.slide-up {
  opacity: 0;
}
</style>

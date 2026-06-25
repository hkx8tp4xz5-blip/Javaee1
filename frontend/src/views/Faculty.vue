<template>
  <div class="faculty-page">
    <NavBar />

    <div class="page-container">
      <h1 class="page-title">师资队伍</h1>

      <div v-loading="loading" class="teacher-grid">
        <TeacherCard
          v-for="teacher in teachers"
          :key="teacher.id"
          :teacher="teacher"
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

.teacher-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(360px, 1fr));
  gap: 20px;
}
</style>

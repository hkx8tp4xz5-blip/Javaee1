<template>
  <div class="teacher-card card">
    <div class="teacher-avatar" :style="{ background: avatarColor }">
      <span class="avatar-text">{{ initial }}</span>
    </div>
    <div class="teacher-info">
      <h3 class="teacher-name">{{ teacher.name }}</h3>
      <span class="teacher-title-tag" :style="{ background: tagBg, color: tagColor }">
        {{ teacher.title || '教师' }}
      </span>
      <p class="teacher-intro">
        {{ teacher.introduction || '暂无简介' }}
      </p>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  teacher: {
    type: Object,
    required: true
  }
})

// 取名字首字母用于头像
const initial = computed(() => {
  if (!props.teacher.name) return '?'
  return props.teacher.name.charAt(0)
})

// 根据名字生成固定颜色
const avatarColor = computed(() => {
  const colors = [
    '#1a73e8', '#34a853', '#ea4335', '#fbbc04',
    '#9c27b0', '#00bcd4', '#ff5722', '#607d8b'
  ]
  if (!props.teacher.name) return colors[0]
  let hash = 0
  for (let i = 0; i < props.teacher.name.length; i++) {
    hash = props.teacher.name.charCodeAt(i) + ((hash << 5) - hash)
  }
  return colors[Math.abs(hash) % colors.length]
})

const tagBg = computed(() => {
  return avatarColor.value + '22'
})

const tagColor = computed(() => {
  return avatarColor.value
})
</script>

<style scoped>
.teacher-card {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 24px;
  cursor: default;
  transition: all 0.3s ease;
}

.teacher-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
}

.teacher-avatar {
  width: 72px;
  height: 72px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.avatar-text {
  font-size: 28px;
  font-weight: 700;
  color: #fff;
}

.teacher-info {
  flex: 1;
  min-width: 0;
}

.teacher-name {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 6px;
}

.teacher-title-tag {
  display: inline-block;
  padding: 2px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
  margin-bottom: 8px;
}

.teacher-intro {
  font-size: 14px;
  color: #606266;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style>

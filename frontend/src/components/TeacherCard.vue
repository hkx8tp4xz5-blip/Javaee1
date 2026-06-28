<template>
  <div class="teacher-card card">
    <!-- 顶部照片区 -->
    <div class="card-photo" @mouseenter="photoHover = true" @mouseleave="photoHover = false">
      <!-- 有照片 -->
      <img
        v-if="teacher.avatar"
        :src="teacher.avatar"
        :alt="teacher.name"
        class="photo-img"
        :class="{ 'photo-zoom': photoHover }"
      />
      <!-- 无照片：首字母渐变头像 -->
      <div
        v-else
        class="photo-initial"
        :style="{ background: avatarGradient }"
        :class="{ 'photo-zoom': photoHover }"
      >
        <span class="initial-text">{{ initial }}</span>
      </div>
    </div>

    <!-- 信息区 -->
    <div class="card-body">
      <div class="name-row">
        <h3 class="teacher-name">{{ teacher.name }}</h3>
        <span
          class="title-tag"
          :style="{ background: tagBg, color: tagColor }"
        >
          {{ teacher.title || '教师' }}
        </span>
      </div>

      <!-- 研究方向标签 -->
      <div v-if="teacher.researchFields || teacher.research" class="research-tags">
        <span
          v-for="(field, i) in researchList"
          :key="i"
          class="research-tag"
          :style="{ background: getTagBg(i), color: getTagColor(i) }"
        >
          {{ field }}
        </span>
      </div>

      <!-- 简介 -->
      <p class="teacher-intro">
        {{ teacher.introduction || '暂无简介' }}
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  teacher: {
    type: Object,
    required: true
  }
})

const photoHover = ref(false)

// 首字母
const initial = computed(() => {
  if (!props.teacher.name) return '?'
  return props.teacher.name.charAt(0)
})

// 颜色循环
const colorPalette = [
  { bg: 'linear-gradient(135deg, #1a73e8, #4a9eff)' },
  { bg: 'linear-gradient(135deg, #34a853, #66bb6a)' },
  { bg: 'linear-gradient(135deg, #ea4335, #f06292)' },
  { bg: 'linear-gradient(135deg, #fbbc04, #ffb300)' },
  { bg: 'linear-gradient(135deg, #9c27b0, #ce93d8)' },
  { bg: 'linear-gradient(135deg, #00bcd4, #4dd0e1)' },
  { bg: 'linear-gradient(135deg, #ff5722, #ff8a65)' },
  { bg: 'linear-gradient(135deg, #607d8b, #90a4ae)' },
]

// 根据名字 hash 选色
const colorIndex = computed(() => {
  if (!props.teacher.name) return 0
  let hash = 0
  for (let i = 0; i < props.teacher.name.length; i++) {
    hash = props.teacher.name.charCodeAt(i) + ((hash << 5) - hash)
  }
  return Math.abs(hash) % colorPalette.length
})

const avatarGradient = computed(() => colorPalette[colorIndex.value].bg)

const tagColor = computed(() => {
  const map = ['#1a73e8', '#34a853', '#ea4335', '#fbbc04', '#9c27b0', '#00bcd4', '#ff5722', '#607d8b']
  return map[colorIndex.value]
})

const tagBg = computed(() => tagColor.value + '18')

// 研究方向列表
const researchList = computed(() => {
  const raw = props.teacher.researchFields || props.teacher.research || ''
  if (Array.isArray(raw)) return raw
  return raw.split(/[,;，；、]/).map(s => s.trim()).filter(Boolean).slice(0, 3)
})

const tagColors = ['#1a73e8', '#34a853', '#ea4335', '#00bcd4', '#9c27b0', '#fbbc04']
function getTagBg(i) {
  return tagColors[i % tagColors.length] + '14'
}
function getTagColor(i) {
  return tagColors[i % tagColors.length]
}
</script>

<style scoped>
.teacher-card {
  display: flex;
  flex-direction: column;
  padding: 0;
  overflow: hidden;
  border-radius: var(--radius-md);
  background: var(--bg-white);
  border: 1px solid var(--border-light);
  box-shadow: var(--shadow-sm);
  transition: transform var(--transition-base), box-shadow var(--transition-base);
  cursor: default;
}

.teacher-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-lg);
}

/* ======== 照片区 ======== */
.card-photo {
  width: 100%;
  height: 200px;
  overflow: hidden;
  position: relative;
  flex-shrink: 0;
}

.photo-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform var(--transition-slow);
}

.photo-img.photo-zoom {
  transform: scale(1.08);
}

.photo-initial {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: transform var(--transition-slow);
}

.photo-initial.photo-zoom {
  transform: scale(1.06);
}

.initial-text {
  font-family: var(--font-display);
  font-size: 72px;
  font-weight: 700;
  color: rgba(255, 255, 255, 0.90);
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.10);
  line-height: 1;
}

/* ======== 信息区 ======== */
.card-body {
  padding: var(--space-5) var(--space-6) var(--space-6);
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.name-row {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.teacher-name {
  font-family: var(--font-display);
  font-size: var(--text-lg);
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.title-tag {
  display: inline-block;
  padding: 2px 12px;
  border-radius: var(--radius-full);
  font-size: var(--text-xs);
  font-weight: 500;
  line-height: 1.6;
  flex-shrink: 0;
}

/* 研究方向标签 */
.research-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}

.research-tag {
  display: inline-block;
  padding: 2px 10px;
  border-radius: var(--radius-sm);
  font-size: 12px;
  font-weight: 500;
  line-height: 1.6;
}

/* 简介 */
.teacher-intro {
  font-size: var(--text-sm);
  color: var(--text-secondary);
  line-height: 1.7;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
  text-overflow: ellipsis;
  margin-top: auto;
}
</style>

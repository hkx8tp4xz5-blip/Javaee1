<template>
  <header class="navbar-wrapper">
    <div class="navbar-inner">
      <!-- Logo区域 -->
      <div class="logo" @click="$router.push('/')">
        <div class="logo-icon">
          <svg viewBox="0 0 40 40" width="36" height="36" fill="none">
            <rect width="40" height="40" rx="8" fill="#1a73e8"/>
            <text x="20" y="28" text-anchor="middle" fill="white" font-size="22" font-weight="bold" font-family="sans-serif">理</text>
          </svg>
        </div>
        <span class="logo-text">智慧理院</span>
      </div>

      <!-- 导航菜单 -->
      <el-menu
        :default-active="activeRoute"
        mode="horizontal"
        :ellipsis="false"
        @select="handleSelect"
      >
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/about">学院概况</el-menu-item>
        <el-menu-item index="/faculty">师资队伍</el-menu-item>
        <el-menu-item index="/news">通知公告</el-menu-item>
        <el-menu-item index="/contact">联系我们</el-menu-item>
      </el-menu>

      <!-- 右侧管理入口 -->
      <div class="navbar-right">
        <el-button size="small" circle @click="$router.push('/admin/login')">
          <el-icon><Setting /></el-icon>
        </el-button>
      </div>
    </div>
  </header>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

const activeRoute = computed(() => {
  // 返回顶级路径用于高亮
  const path = route.path
  if (path.startsWith('/news/')) return '/news'
  if (path === '/') return '/'
  // 匹配一级路径
  const matched = ['/about', '/faculty', '/news', '/contact']
  for (const m of matched) {
    if (path === m || path.startsWith(m + '/')) return m
  }
  return '/'
})

function handleSelect(index) {
  router.push(index)
}
</script>

<style scoped>
.navbar-wrapper {
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.navbar-inner {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  padding: 0 20px;
  height: 64px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  margin-right: 32px;
  flex-shrink: 0;
}

.logo-icon {
  display: flex;
  align-items: center;
}

.logo-text {
  font-size: 20px;
  font-weight: 700;
  color: #1a73e8;
  white-space: nowrap;
}

/* 覆盖 el-menu 水平模式样式 */
:deep(.el-menu--horizontal) {
  flex: 1;
  height: 64px;
  border-bottom: none !important;
  background: transparent;
}

:deep(.el-menu--horizontal > .el-menu-item) {
  height: 64px;
  line-height: 64px;
  font-size: 15px;
  color: #303133;
  border-bottom: 2px solid transparent;
  margin: 0 4px;
}

:deep(.el-menu--horizontal > .el-menu-item:hover) {
  color: #1a73e8;
  background: transparent;
}

:deep(.el-menu--horizontal > .el-menu-item.is-active) {
  color: #1a73e8 !important;
  border-bottom-color: #1a73e8 !important;
  font-weight: 600;
}

.navbar-right {
  flex-shrink: 0;
  margin-left: 16px;
}
</style>

<template>
  <div class="admin-layout">
    <!-- 左侧侧边栏 -->
    <aside class="admin-sidebar">
      <div class="sidebar-logo" @click="$router.push('/')">
        <svg viewBox="0 0 40 40" width="32" height="32" fill="none">
          <rect width="40" height="40" rx="8" fill="white"/>
          <text x="20" y="28" text-anchor="middle" fill="#1a73e8" font-size="22" font-weight="bold" font-family="sans-serif">理</text>
        </svg>
        <span class="sidebar-title">管理后台</span>
      </div>

      <el-menu
        :default-active="activeMenu"
        router
        :collapse="false"
        class="sidebar-menu"
      >
        <el-menu-item index="/admin/dashboard">
          <el-icon><DataBoard /></el-icon>
          <span>控制台</span>
        </el-menu-item>
        <el-menu-item index="/admin/news">
          <el-icon><List /></el-icon>
          <span>新闻管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/teachers">
          <el-icon><UserFilled /></el-icon>
          <span>教师管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/about">
          <el-icon><InfoFilled /></el-icon>
          <span>学院简介</span>
        </el-menu-item>
      </el-menu>
    </aside>

    <!-- 右侧内容区 -->
    <div class="admin-main">
      <!-- 顶部栏 -->
      <header class="admin-header">
        <div class="header-breadcrumb">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/admin/dashboard' }">管理后台</el-breadcrumb-item>
            <el-breadcrumb-item>{{ route.meta?.title || '' }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="header-right">
          <el-dropdown trigger="click" @command="handleCommand">
            <span class="user-info">
              <span class="user-avatar">{{ (authStore.username || '管').charAt(0) }}</span>
              <span class="user-name">{{ authStore.username || '管理员' }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="home">返回首页</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>

      <!-- 内容区 -->
      <main class="admin-content">
        <div class="content-inner">
          <router-view />
        </div>
      </main>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../../store/auth'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const activeMenu = computed(() => route.path)

function handleCommand(command) {
  if (command === 'logout') {
    authStore.logout()
    router.push('/admin/login')
  } else if (command === 'home') {
    router.push('/')
  }
}
</script>

<style scoped>
.admin-layout {
  min-height: 100vh;
  display: flex;
  background: #f5f7fa;
}

/* ========== 左侧侧边栏 ========== */
.admin-sidebar {
  width: 240px;
  background: linear-gradient(180deg, #0a2a5c 0%, #0d47a1 100%);
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  position: fixed;
  top: 0;
  left: 0;
  bottom: 0;
  z-index: 100;
  overflow-y: auto;
}

.sidebar-logo {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 20px 20px 16px;
  cursor: pointer;
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.sidebar-title {
  font-size: 17px;
  font-weight: 600;
  color: #fff;
  letter-spacing: 1px;
}

.sidebar-menu {
  background: transparent;
  border-right: none;
  padding: 8px 0;
}

.sidebar-menu .el-menu-item {
  color: rgba(255, 255, 255, 0.65);
  height: 48px;
  line-height: 48px;
  margin: 2px 8px;
  border-radius: 8px;
  transition: all var(--transition-fast);
}

.sidebar-menu .el-menu-item:hover {
  background: rgba(255, 255, 255, 0.08);
  color: rgba(255, 255, 255, 0.90);
}

.sidebar-menu .el-menu-item.is-active {
  background: rgba(255, 255, 255, 0.12);
  color: #fff;
  font-weight: 500;
}

.sidebar-menu .el-menu-item .el-icon {
  color: inherit;
  font-size: 18px;
}

/* ========== 右侧主区域 ========== */
.admin-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  margin-left: 240px;
  min-height: 100vh;
}

.admin-header {
  height: 60px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  border-bottom: 1px solid var(--border-color);
  flex-shrink: 0;
  position: sticky;
  top: 0;
  z-index: 50;
}

.header-breadcrumb {
  display: flex;
  align-items: center;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 12px;
  border-radius: 8px;
  transition: background var(--transition-fast);
}

.user-info:hover {
  background: var(--bg-body);
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: linear-gradient(135deg, var(--primary), var(--primary-dark));
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
}

.admin-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

.content-inner {
  max-width: 1200px;
  margin: 0 auto;
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .admin-sidebar {
    width: 60px;
  }

  .sidebar-logo span,
  .sidebar-menu .el-menu-item span {
    display: none;
  }

  .sidebar-title {
    display: none !important;
  }

  .sidebar-logo {
    justify-content: center;
    padding: 16px 0;
  }

  .sidebar-menu .el-menu-item {
    justify-content: center;
    padding: 0;
  }

  .admin-main {
    margin-left: 60px;
  }
}
</style>

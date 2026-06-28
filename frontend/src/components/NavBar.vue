<template>
  <header
    class="navbar-wrapper"
    :class="{ 'is-scrolled': isScrolled }"
    ref="navbarRef"
  >
    <div class="navbar-inner">
      <!-- Logo: 学术盾牌 + 汉字 -->
      <router-link to="/" class="logo">
        <svg class="logo-shield" viewBox="0 0 48 48" width="38" height="38" fill="none" xmlns="http://www.w3.org/2000/svg">
          <!-- 盾牌外形 -->
          <path
            d="M24 2L6 12V22C6 33.6 13.8 44.4 24 48C34.2 44.4 42 33.6 42 22V12L24 2Z"
            fill="currentColor"
            opacity="0.10"
          />
          <path
            d="M24 2L6 12V22C6 33.6 13.8 44.4 24 48C34.2 44.4 42 33.6 42 22V12L24 2Z"
            stroke="currentColor"
            stroke-width="2"
            fill="none"
          />
          <!-- 交叉线条装饰 -->
          <line x1="10" y1="22" x2="38" y2="22" stroke="currentColor" stroke-width="1.2" opacity="0.4" />
          <line x1="24" y1="8" x2="24" y2="42" stroke="currentColor" stroke-width="1.2" opacity="0.4" />
          <!-- 中心十字星 / 书卷符号 -->
          <rect x="20" y="16" width="8" height="10" rx="1" stroke="currentColor" stroke-width="1.5" fill="none" />
          <line x1="20" y1="30" x2="28" y2="30" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" />
          <!-- 顶部光晕圆点 -->
          <circle cx="24" cy="7" r="2" fill="currentColor" opacity="0.6" />
        </svg>
        <span class="logo-text">理学院</span>
      </router-link>

      <!-- 导航菜单 -->
      <nav class="nav-menu">
        <router-link
          v-for="item in navItems"
          :key="item.path"
          :to="item.path"
          class="nav-item"
          :class="{ 'is-active': isActive(item.path) }"
        >
          <span class="nav-label">{{ item.label }}</span>
          <span class="nav-indicator"></span>
        </router-link>
      </nav>

      <!-- 右侧管理入口 -->
      <div class="navbar-right">
        <router-link to="/admin/login" class="admin-btn">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="12" cy="12" r="3" />
            <path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06A1.65 1.65 0 0 0 4.68 15a1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06A1.65 1.65 0 0 0 9 4.68a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06A1.65 1.65 0 0 0 19.4 9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z" />
          </svg>
          <span>管理入口</span>
        </router-link>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const navbarRef = ref(null)
const isScrolled = ref(false)

const navItems = [
  { path: '/', label: '首页' },
  { path: '/about', label: '学院概况' },
  { path: '/faculty', label: '师资队伍' },
  { path: '/news', label: '通知公告' },
  { path: '/contact', label: '联系我们' }
]

function isActive(path) {
  if (path === '/') return route.path === '/'
  if (path === '/news') return route.path.startsWith('/news')
  return route.path.startsWith(path)
}

let scrollHandler = null

onMounted(() => {
  scrollHandler = () => {
    isScrolled.value = window.scrollY > 20
  }
  window.addEventListener('scroll', scrollHandler, { passive: true })
})

onUnmounted(() => {
  if (scrollHandler) {
    window.removeEventListener('scroll', scrollHandler)
  }
})
</script>

<style scoped>
/* ========================================================
   NavBar — 毛玻璃 · 学术蓝调
   ======================================================== */

.navbar-wrapper {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  height: var(--navbar-height, 68px);
  background: rgba(255, 255, 255, 0.72);
  backdrop-filter: blur(20px) saturate(180%);
  -webkit-backdrop-filter: blur(20px) saturate(180%);
  border-bottom: 1px solid rgba(232, 232, 240, 0.50);
  transition:
    height var(--transition-base),
    background var(--transition-base),
    box-shadow var(--transition-base);
}

.navbar-wrapper.is-scrolled {
  height: var(--navbar-height-scrolled, 56px);
  background: rgba(255, 255, 255, 0.85);
  box-shadow: 0 1px 8px rgba(13, 71, 161, 0.06);
}

/* ---------- 内容容器 ---------- */
.navbar-inner {
  max-width: var(--content-max-width, 1200px);
  margin: 0 auto;
  padding: 0 24px;
  height: 100%;
  display: flex;
  align-items: center;
  gap: 32px;
}

/* ---------- Logo ---------- */
.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  text-decoration: none;
  flex-shrink: 0;
  color: var(--primary-dark, #0d47a1);
  transition: opacity var(--transition-fast);
}

.logo:hover {
  opacity: 0.85;
}

.logo-shield {
  flex-shrink: 0;
  transition: transform var(--transition-fast);
}

.logo:hover .logo-shield {
  transform: scale(1.05);
}

.logo-text {
  font-family: var(--font-display, 'Noto Serif SC', serif);
  font-size: 1.25rem;
  font-weight: 700;
  color: var(--primary-dark, #0d47a1);
  letter-spacing: 0.05em;
  white-space: nowrap;
}

/* ---------- 导航菜单 ---------- */
.nav-menu {
  display: flex;
  align-items: center;
  gap: 2px;
  flex: 1;
  justify-content: center;
}

.nav-item {
  position: relative;
  display: flex;
  align-items: center;
  padding: 0 18px;
  height: 100%;
  text-decoration: none;
  font-size: 0.875rem;
  font-weight: 500;
  color: var(--text-secondary, #7a7a93);
  letter-spacing: 0.3px;
  transition: color var(--transition-fast);
  white-space: nowrap;
}

.nav-item:hover {
  color: var(--primary, #1a73e8);
}

.nav-item.is-active {
  color: var(--primary-dark, #0d47a1);
  font-weight: 600;
}

/* 导航标签（确保稳定布局） */
.nav-label {
  position: relative;
  z-index: 1;
}

/* --- 底部指示器（活动态：渐变线条从左到右展开） --- */
.nav-indicator {
  position: absolute;
  bottom: 0;
  left: 50%;
  width: 0;
  height: 3px;
  background: linear-gradient(90deg, var(--primary, #1a73e8), var(--primary-dark, #0d47a1));
  border-radius: 3px 3px 0 0;
  transition: width var(--transition-base), left var(--transition-base);
  transform: translateX(-50%);
}

.nav-item.is-active .nav-indicator {
  width: 70%;
}

.nav-item:hover .nav-indicator {
  width: 40%;
}

.nav-item.is-active:hover .nav-indicator {
  width: 70%;
}

/* --- hover 底部小点动画 --- */
.nav-item::after {
  content: '';
  position: absolute;
  bottom: 6px;
  left: 50%;
  width: 4px;
  height: 4px;
  background: var(--primary, #1a73e8);
  border-radius: 50%;
  opacity: 0;
  transform: translateX(-50%) scale(0);
  transition: opacity var(--transition-fast), transform var(--transition-fast);
}

.nav-item:hover::after {
  opacity: 1;
  transform: translateX(-50%) scale(1);
}

.nav-item.is-active::after {
  display: none;
}

/* ---------- 管理入口按钮 ---------- */
.navbar-right {
  flex-shrink: 0;
}

.admin-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 7px 16px;
  border-radius: 9999px;
  font-size: 0.8125rem;
  font-weight: 500;
  color: var(--primary, #1a73e8);
  background: var(--primary-light, #f0f4ff);
  border: 1px solid rgba(26, 115, 232, 0.12);
  text-decoration: none;
  transition:
    background var(--transition-fast),
    border-color var(--transition-fast),
    box-shadow var(--transition-fast);
}

.admin-btn:hover {
  background: #e3ecfa;
  border-color: rgba(26, 115, 232, 0.25);
  box-shadow: 0 2px 8px rgba(26, 115, 232, 0.10);
  color: var(--primary-dark, #0d47a1);
}

/* ========================================================
   响应式
   ======================================================== */
@media (max-width: 768px) {
  .navbar-inner {
    padding: 0 16px;
    gap: 16px;
  }

  .nav-item {
    padding: 0 10px;
    font-size: 0.8125rem;
  }

  .logo-text {
    font-size: 1.05rem;
  }

  .admin-btn span {
    display: none;
  }

  .admin-btn {
    padding: 7px 10px;
  }
}

@media (max-width: 480px) {
  .nav-item {
    padding: 0 6px;
    font-size: 0.75rem;
  }

  .logo-text {
    font-size: 0.9375rem;
  }

  .logo-shield {
    width: 30px;
    height: 30px;
  }
}
</style>

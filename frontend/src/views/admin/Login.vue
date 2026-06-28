<template>
  <div class="login-page">
    <!-- 浮动几何装饰 -->
    <div class="floating-shapes">
      <div class="shape shape-1"></div>
      <div class="shape shape-2"></div>
      <div class="shape shape-3"></div>
      <div class="shape shape-4"></div>
    </div>

    <div class="login-container fade-in">
      <div class="login-header">
        <div class="login-logo">
          <svg viewBox="0 0 48 48" width="56" height="56" fill="none">
            <rect width="48" height="48" rx="12" fill="url(#lg)" />
            <defs>
              <linearGradient id="lg" x1="0" y1="0" x2="48" y2="48">
                <stop offset="0%" stop-color="#1a73e8" />
                <stop offset="100%" stop-color="#0d47a1" />
              </linearGradient>
            </defs>
            <text x="24" y="32" text-anchor="middle" fill="white" font-size="26" font-weight="bold" font-family="sans-serif">理</text>
          </svg>
        </div>
        <h2 class="login-title">智慧理院管理后台</h2>
        <p class="login-desc">请使用管理员账号登录</p>
      </div>

      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="0"
        size="large"
        @keyup.enter="handleLogin"
      >
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="用户名"
            :prefix-icon="User"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="密码"
            :prefix-icon="Lock"
            show-password
          />
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            class="login-btn"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
        </el-form-item>
      </el-form>

      <div class="login-footer">
        <el-button text @click="$router.push('/')">返回首页</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { User, Lock } from '@element-plus/icons-vue'
import { useAuthStore } from '../../store/auth'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()
const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      const success = await authStore.login(form.username, form.password)
      if (success) {
        const redirect = route.query.redirect || '/admin/dashboard'
        router.push(redirect)
      }
    } finally {
      loading.value = false
    }
  })
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #0a2a5c 0%, #0d47a1 40%, #1a73e8 100%);
  position: relative;
  overflow: hidden;
}

/* ========== 浮动几何装饰 ========== */
.floating-shapes {
  position: absolute;
  inset: 0;
  pointer-events: none;
  overflow: hidden;
}

.shape {
  position: absolute;
  border-radius: 50%;
  opacity: 0.06;
}

.shape-1 {
  width: 400px;
  height: 400px;
  background: #fff;
  top: -120px;
  right: -80px;
  animation: float-shape 12s ease-in-out infinite alternate;
}

.shape-2 {
  width: 280px;
  height: 280px;
  background: var(--accent-gold);
  bottom: -60px;
  left: -60px;
  animation: float-shape 10s ease-in-out infinite alternate-reverse;
}

.shape-3 {
  width: 160px;
  height: 160px;
  background: rgba(255, 255, 255, 0.5);
  top: 40%;
  left: 8%;
  border-radius: 30% 70% 70% 30% / 30% 30% 70% 70%;
  animation: float-shape 15s ease-in-out infinite alternate;
}

.shape-4 {
  width: 100px;
  height: 100px;
  background: rgba(255, 255, 255, 0.3);
  bottom: 25%;
  right: 12%;
  border-radius: 50% 50% 50% 50% / 60% 60% 40% 40%;
  animation: float-shape 8s ease-in-out infinite alternate-reverse;
}

@keyframes float-shape {
  0% { transform: translate(0, 0) rotate(0deg); }
  100% { transform: translate(30px, -30px) rotate(15deg); }
}

/* ========== 登录卡片 ========== */
.login-container {
  width: 400px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  border-radius: var(--radius-lg);
  padding: 44px 40px 36px;
  box-shadow: 0 16px 60px rgba(0, 0, 0, 0.20);
  position: relative;
  z-index: 2;
  border: 1px solid rgba(255, 255, 255, 0.20);
}

.login-header {
  text-align: center;
  margin-bottom: 36px;
}

.login-logo {
  margin-bottom: 18px;
  display: flex;
  justify-content: center;
}

.login-title {
  font-family: var(--font-display);
  font-size: 22px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 8px;
}

.login-desc {
  font-size: 14px;
  color: var(--text-secondary);
}

/* ========== 表单 ========== */
.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  letter-spacing: 2px;
  border-radius: var(--radius-sm);
}

.login-footer {
  text-align: center;
  margin-top: 16px;
}

/* ========== 响应式 ========== */
@media (max-width: 480px) {
  .login-container {
    width: 92%;
    padding: 32px 24px 28px;
    margin: 0 16px;
  }

  .shape-1,
  .shape-2 {
    display: none;
  }
}
</style>

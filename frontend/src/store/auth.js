import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import userApi from '../api/user'
import { ElMessage } from 'element-plus'

export const useAuthStore = defineStore('auth', () => {
  // 从 localStorage 初始化状态
  const token = ref(localStorage.getItem('token') || '')
  const username = ref(localStorage.getItem('username') || '')

  const isLoggedIn = computed(() => !!token.value)

  /**
   * 登录
   * @param {string} usernameInput
   * @param {string} password
   */
  async function login(usernameInput, password) {
    try {
      const res = await userApi.login({ username: usernameInput, password })
      const data = res.data || res
      token.value = data.token
      username.value = data.username || usernameInput
      // 持久化存储
      localStorage.setItem('token', data.token)
      localStorage.setItem('username', username.value)
      ElMessage.success('登录成功')
      return true
    } catch (error) {
      ElMessage.error(error.response?.data?.message || '登录失败')
      return false
    }
  }

  /**
   * 登出
   */
  function logout() {
    token.value = ''
    username.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('username')
  }

  return { token, username, isLoggedIn, login, logout }
})

import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { loginApi, logoutApi, getUserInfoApi, registerApi } from '@/api/user'

export const useUserStore = defineStore('user', () => {
  // State
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(null)
  const isLoggedIn = computed(() => !!token.value && !!userInfo.value)
  const isAdmin = computed(() => userInfo.value?.role === 1)

  // Actions
  const login = async (loginData) => {
    const res = await loginApi(loginData)
    token.value = res.data.token || 'session'
    userInfo.value = res.data
    localStorage.setItem('token', token.value)
    return res
  }

  const register = async (registerData) => {
    return await registerApi(registerData)
  }

  const logout = async () => {
    try {
      await logoutApi()
    } finally {
      token.value = ''
      userInfo.value = null
      localStorage.removeItem('token')
    }
  }

  const fetchUserInfo = async () => {
    const res = await getUserInfoApi()
    userInfo.value = res.data
    return res
  }

  const updateUserInfo = (data) => {
    userInfo.value = { ...userInfo.value, ...data }
  }

  return {
    token,
    userInfo,
    isLoggedIn,
    isAdmin,
    login,
    register,
    logout,
    fetchUserInfo,
    updateUserInfo
  }
})

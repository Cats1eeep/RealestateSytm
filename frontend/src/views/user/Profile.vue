<template>
  <div class="profile-page">
    <div class="container">
      <h2 class="page-title">个人中心</h2>

      <el-tabs v-model="activeTab" class="profile-tabs">
        <el-tab-pane label="基本资料" name="basic">
          <el-form :model="userForm" :rules="userRules" ref="userFormRef" label-width="100px" class="profile-form">
            <el-form-item label="用户名">
              <el-input v-model="userForm.username" disabled />
            </el-form-item>

            <el-form-item label="昵称" prop="nickname">
              <el-input v-model="userForm.nickname" placeholder="请输入昵称" />
            </el-form-item>

            <el-form-item label="手机号" prop="phone">
              <el-input v-model="userForm.phone" placeholder="请输入手机号" />
            </el-form-item>

            <el-form-item label="邮箱" prop="email">
              <el-input v-model="userForm.email" placeholder="请输入邮箱" />
            </el-form-item>

            <el-form-item>
              <el-button type="primary" @click="updateProfile" :loading="updating">保存修改</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>

        <el-tab-pane label="修改密码" name="password">
          <el-form :model="passwordForm" :rules="passwordRules" ref="passwordFormRef" label-width="100px"
            class="profile-form">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="passwordForm.oldPassword" type="password" placeholder="请输入原密码" show-password />
            </el-form-item>

            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="passwordForm.newPassword" type="password" placeholder="请输入新密码" show-password />
            </el-form-item>

            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input v-model="passwordForm.confirmPassword" type="password" placeholder="请再次输入新密码"
                show-password />
            </el-form-item>

            <el-form-item>
              <el-button type="primary" @click="updatePassword" :loading="updatingPassword">修改密码</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { updateUserApi, updatePasswordApi } from '@/api/user'

const userStore = useUserStore()
const activeTab = ref('basic')

// 用户资料表单
const userFormRef = ref(null)
const updating = ref(false)
const userForm = reactive({
  username: '',
  nickname: '',
  phone: '',
  email: ''
})

const userRules = {
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }
  ]
}

// 密码表单
const passwordFormRef = ref(null)
const updatingPassword = ref(false)
const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const validateConfirmPassword = (rule, value, callback) => {
  if (value !== passwordForm.newPassword) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const passwordRules = {
  oldPassword: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' }
  ]
}

const updateProfile = async () => {
  const valid = await userFormRef.value.validate().catch(() => false)
  if (!valid) return

  updating.value = true
  try {
    await updateUserApi({
      nickname: userForm.nickname,
      phone: userForm.phone,
      email: userForm.email
    })
    userStore.updateUserInfo({
      nickname: userForm.nickname,
      phone: userForm.phone,
      email: userForm.email
    })
    ElMessage.success('修改成功')
  } finally {
    updating.value = false
  }
}

const updatePassword = async () => {
  const valid = await passwordFormRef.value.validate().catch(() => false)
  if (!valid) return

  updatingPassword.value = true
  try {
    await updatePasswordApi({
      oldPassword: passwordForm.oldPassword,
      newPassword: passwordForm.newPassword,
      confirmPassword: passwordForm.confirmPassword
    })
    ElMessage.success('密码修改成功')
    passwordForm.oldPassword = ''
    passwordForm.newPassword = ''
    passwordForm.confirmPassword = ''
  } finally {
    updatingPassword.value = false
  }
}

onMounted(() => {
  const userInfo = userStore.userInfo
  if (userInfo) {
    userForm.username = userInfo.username
    userForm.nickname = userInfo.nickname || ''
    userForm.phone = userInfo.phone || ''
    userForm.email = userInfo.email || ''
  }
})
</script>

<style scoped lang="scss">
.profile-page {
  padding: 20px 0;

  .container {
    max-width: 800px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .page-title {
    font-size: 24px;
    margin-bottom: 20px;
    color: #303133;
  }

  .profile-tabs {
    background-color: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    .profile-form {
      max-width: 500px;
      margin-top: 20px;
    }
  }
}
</style>

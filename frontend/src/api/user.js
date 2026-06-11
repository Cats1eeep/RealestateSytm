import request from '@/utils/request'

// 用户注册
export const registerApi = (data) => request.post('/user/register', data)

// 用户登录
export const loginApi = (data) => request.post('/user/login', data)

// 用户退出
export const logoutApi = () => request.post('/user/logout')

// 获取当前用户信息
export const getUserInfoApi = () => request.get('/user/info')

// 修改用户信息
export const updateUserApi = (data) => request.put('/user/update', data)

// 修改密码
export const updatePasswordApi = (data) => request.put('/user/password', data)

// 获取验证码
export const getCaptchaApi = () => request.get('/captcha')

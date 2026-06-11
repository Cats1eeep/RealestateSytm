import request from '@/utils/request'

// 获取用户列表
export const getAdminUsersApi = (params) => request.get('/admin/users', { params })

// 获取用户详情
export const getAdminUserDetailApi = (id) => request.get(`/admin/user/${id}`)

// 修改用户状态
export const updateUserStatusApi = (data) => request.put('/admin/user/status', data)

// 删除用户
export const deleteUserApi = (id) => request.delete(`/admin/user/${id}`)

// 获取所有房源（管理员）
export const getAdminHousesApi = (params) => request.get('/admin/houses', { params })

// 审核房源
export const auditHouseApi = (data) => request.put('/admin/house/audit', data)

// 获取统计数据
export const getStatisticsApi = () => request.get('/admin/statistics')

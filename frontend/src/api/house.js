import request from '@/utils/request'

// 获取房源列表
export const getHouseListApi = (params) => request.get('/house/list', { params })

// 获取房源详情
export const getHouseDetailApi = (id) => request.get(`/house/detail/${id}`)

// 搜索房源
export const searchHouseApi = (params) => request.get('/house/search', { params })

// 新增房源（管理员）
export const createHouseApi = (data) => request.post('/house', data)

// 编辑房源（管理员）
export const updateHouseApi = (data) => request.put('/house', data)

// 删除房源（管理员）
export const deleteHouseApi = (id) => request.delete(`/house/${id}`)

// 获取所有房源（管理员）
export const getAdminHousesApi = (params) => request.get('/admin/houses', { params })

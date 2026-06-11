import request from '@/utils/request'

// 获取收藏列表
export const getFavoriteListApi = (params) => request.get('/favorite/list', { params })

// 添加收藏
export const addFavoriteApi = (data) => request.post('/favorite/add', data)

// 取消收藏
export const removeFavoriteApi = (houseId) => request.delete(`/favorite/remove/${houseId}`)

import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { getFavoriteListApi, addFavoriteApi, removeFavoriteApi } from '@/api/favorite'

export const useFavoriteStore = defineStore('favorite', () => {
  // State
  const favoriteList = ref([])
  const favoriteIds = ref(new Set())
  const loading = ref(false)
  const pagination = ref({
    page: 1,
    size: 10,
    total: 0
  })

  // Getters
  const isFavorited = computed(() => (houseId) => favoriteIds.value.has(houseId))

  // Actions
  const fetchFavorites = async (params = {}) => {
    loading.value = true
    try {
      const res = await getFavoriteListApi({
        ...pagination.value,
        ...params
      })
      favoriteList.value = res.data.list
      pagination.value.total = res.data.total
      favoriteIds.value = new Set(res.data.list.map(f => f.houseId))
      return res
    } finally {
      loading.value = false
    }
  }

  const addFavorite = async (houseId) => {
    await addFavoriteApi({ houseId })
    favoriteIds.value.add(houseId)
  }

  const removeFavorite = async (houseId) => {
    await removeFavoriteApi(houseId)
    favoriteIds.value.delete(houseId)
    // 从列表中移除
    favoriteList.value = favoriteList.value.filter(f => f.houseId !== houseId)
  }

  const toggleFavorite = async (houseId) => {
    if (favoriteIds.value.has(houseId)) {
      await removeFavorite(houseId)
    } else {
      await addFavorite(houseId)
    }
  }

  return {
    favoriteList,
    favoriteIds,
    loading,
    pagination,
    isFavorited,
    fetchFavorites,
    addFavorite,
    removeFavorite,
    toggleFavorite
  }
})

import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { getHouseListApi, getHouseDetailApi, searchHouseApi } from '@/api/house'

export const useHouseStore = defineStore('house', () => {
  // State
  const houseList = ref([])
  const currentHouse = ref(null)
  const loading = ref(false)

  const searchParams = ref({
    region: '',
    houseType: '',
    minPrice: null,
    maxPrice: null,
    minArea: null,
    maxArea: null,
    keyword: ''
  })

  const pagination = ref({
    page: 1,
    size: 10,
    total: 0,
    pages: 0
  })

  // Getters
  const hasMore = computed(() => pagination.value.page < pagination.value.pages)

  // Actions
  const fetchHouseList = async (params = {}) => {
    loading.value = true
    try {
      // 清理参数：将空字符串转换为 undefined，避免后端 SQL 判断问题
      const cleanParams = {}
      Object.keys(searchParams.value).forEach(key => {
        const value = searchParams.value[key]
        if (value !== '' && value !== null && value !== undefined) {
          cleanParams[key] = value
        }
      })

      const res = await getHouseListApi({
        ...cleanParams,
        ...pagination.value,
        ...params
      })
      houseList.value = res.data.list
      pagination.value = {
        page: res.data.page,
        size: res.data.size,
        total: res.data.total,
        pages: res.data.pages
      }
      return res
    } finally {
      loading.value = false
    }
  }

  const fetchHouseDetail = async (id) => {
    loading.value = true
    try {
      const res = await getHouseDetailApi(id)
      currentHouse.value = res.data
      return res
    } finally {
      loading.value = false
    }
  }

  const searchHouses = async (params = {}) => {
    loading.value = true
    try {
      const res = await searchHouseApi({
        ...pagination.value,
        ...params
      })
      houseList.value = res.data.list
      pagination.value = {
        page: res.data.page,
        size: res.data.size,
        total: res.data.total,
        pages: res.data.pages
      }
      return res
    } finally {
      loading.value = false
    }
  }

  const updateSearchParams = (params) => {
    searchParams.value = { ...searchParams.value, ...params }
  }

  const resetSearchParams = () => {
    searchParams.value = {
      region: '',
      houseType: '',
      minPrice: null,
      maxPrice: null,
      minArea: null,
      maxArea: null,
      keyword: ''
    }
  }

  const setPage = (page) => {
    pagination.value.page = page
  }

  return {
    houseList,
    currentHouse,
    loading,
    searchParams,
    pagination,
    hasMore,
    fetchHouseList,
    fetchHouseDetail,
    searchHouses,
    updateSearchParams,
    resetSearchParams,
    setPage
  }
})

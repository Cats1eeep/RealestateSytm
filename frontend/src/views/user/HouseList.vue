<template>
  <div class="house-list-page">
    <div class="container">
      <!-- 筛选区域 -->
      <div class="filter-section">
        <el-form :inline="true" class="filter-form">
          <el-form-item label="区域">
            <el-select v-model="filters.region" placeholder="选择区域" clearable @change="handleFilter">
              <el-option v-for="item in regionOptions" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>

          <el-form-item label="房型">
            <el-select v-model="filters.houseType" placeholder="选择房型" clearable @change="handleFilter">
              <el-option v-for="item in houseTypeOptions" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>

          <el-form-item label="总价">
            <el-input-number v-model="filters.minPrice" :min="0" placeholder="最低" @change="handleFilter" />
            <span class="separator">-</span>
            <el-input-number v-model="filters.maxPrice" :min="0" placeholder="最高" @change="handleFilter" />
            <span class="unit">万</span>
          </el-form-item>

          <el-form-item label="面积">
            <el-input-number v-model="filters.minArea" :min="0" placeholder="最小" @change="handleFilter" />
            <span class="separator">-</span>
            <el-input-number v-model="filters.maxArea" :min="0" placeholder="最大" @change="handleFilter" />
            <span class="unit">㎡</span>
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="handleFilter">筛选</el-button>
            <el-button @click="resetFilter">重置</el-button>
          </el-form-item>
        </el-form>

        <!-- 搜索框 -->
        <div class="search-box">
          <el-input
            v-model="keyword"
            placeholder="搜索小区名、地址"
            clearable
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button @click="handleSearch">搜索</el-button>
            </template>
          </el-input>
        </div>
      </div>

      <!-- 房源列表 -->
      <div class="house-list">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="house in houseStore.houseList" :key="house.id">
            <HouseCard :house="house" @click="goToDetail(house.id)" />
          </el-col>
        </el-row>

        <!-- 空状态 -->
        <el-empty v-if="!houseStore.loading && houseStore.houseList.length === 0" description="暂无房源数据" />

        <!-- 加载中 -->
        <div v-if="houseStore.loading" class="loading-wrapper">
          <el-skeleton :rows="3" animated />
        </div>
      </div>

      <!-- 分页 -->
      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="houseStore.pagination.page"
          v-model:page-size="houseStore.pagination.size"
          :total="houseStore.pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useHouseStore } from '@/stores/house'
import HouseCard from '@/components/HouseCard.vue'

const router = useRouter()
const route = useRoute()
const houseStore = useHouseStore()

const keyword = ref('')

const filters = reactive({
  region: '',
  houseType: '',
  minPrice: null,
  maxPrice: null,
  minArea: null,
  maxArea: null
})

const regionOptions = ['和平区', '河东区', '河西区', '南开区', '河北区', '红桥区', '东丽区', '西青区', '津南区', '北辰区', '武清区', '宝坻区', '滨海新区', '宁河区', '静海区', '蓟州区']
const houseTypeOptions = ['一室', '两室', '三室', '四室', '五室及以上']

const goToDetail = (id) => {
  router.push(`/house/${id}`)
}

const handleFilter = () => {
  houseStore.updateSearchParams({
    region: filters.region,
    houseType: filters.houseType,
    minPrice: filters.minPrice,
    maxPrice: filters.maxPrice,
    minArea: filters.minArea,
    maxArea: filters.maxArea
  })
  houseStore.setPage(1)
  houseStore.fetchHouseList()
}

const resetFilter = () => {
  filters.region = ''
  filters.houseType = ''
  filters.minPrice = null
  filters.maxPrice = null
  filters.minArea = null
  filters.maxArea = null
  keyword.value = ''
  houseStore.resetSearchParams()
  houseStore.setPage(1)
  houseStore.fetchHouseList()
}

const handleSearch = () => {
  if (keyword.value.trim()) {
    houseStore.searchHouses({ keyword: keyword.value })
  } else {
    houseStore.fetchHouseList()
  }
}

const handlePageChange = (page) => {
  houseStore.setPage(page)
  houseStore.fetchHouseList()
}

const handleSizeChange = (size) => {
  houseStore.pagination.size = size
  houseStore.setPage(1)
  houseStore.fetchHouseList()
}

onMounted(() => {
  // 从URL参数中获取搜索关键词
  if (route.query.keyword) {
    keyword.value = route.query.keyword
    handleSearch()
  } else {
    houseStore.fetchHouseList()
  }
})
</script>

<style scoped lang="scss">
.house-list-page {
  padding: 20px 0;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .filter-section {
    background-color: #fff;
    padding: 20px;
    border-radius: 8px;
    margin-bottom: 20px;

    .filter-form {
      display: flex;
      flex-wrap: wrap;
      gap: 10px;

      .separator {
        margin: 0 10px;
        color: #909399;
      }

      .unit {
        margin-left: 5px;
        color: #606266;
      }
    }

    .search-box {
      margin-top: 15px;
      max-width: 400px;
    }
  }

  .house-list {
    min-height: 400px;

    .loading-wrapper {
      padding: 20px;
    }
  }

  .pagination-wrapper {
    display: flex;
    justify-content: center;
    margin-top: 30px;
    padding: 20px 0;
  }
}
</style>

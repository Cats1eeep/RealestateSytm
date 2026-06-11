<template>
  <div class="home-page">
    <!-- Banner区域 -->
    <div class="banner">
      <div class="banner-content">
        <h1>找到您的理想家园</h1>
        <p>海量真实房源，专业服务团队，让买房更简单</p>
        <div class="search-box">
          <el-input
            v-model="searchKeyword"
            placeholder="请输入小区名、区域或地址"
            size="large"
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button type="primary" @click="handleSearch">
                <el-icon><Search /></el-icon>搜索
              </el-button>
            </template>
          </el-input>
        </div>
      </div>
    </div>

    <!-- 特色服务 -->
    <div class="features">
      <div class="container">
        <div class="feature-item">
          <el-icon size="48" color="#409EFF"><House /></el-icon>
          <h3>真实房源</h3>
          <p>所有房源经过严格审核，确保信息真实可靠</p>
        </div>
        <div class="feature-item">
          <el-icon size="48" color="#67C23A"><Check /></el-icon>
          <h3>专业服务</h3>
          <p>专业顾问一对一服务，全程陪同看房</p>
        </div>
        <div class="feature-item">
          <el-icon size="48" color="#E6A23C"><Star /></el-icon>
          <h3>品质保障</h3>
          <p>严格筛选优质房源，为您提供最佳选择</p>
        </div>
      </div>
    </div>

    <!-- 推荐房源 -->
    <div class="recommended-houses">
      <div class="container">
        <div class="section-header">
          <h2>推荐房源</h2>
          <router-link to="/houses" class="more-link">
            查看更多 <el-icon><ArrowRight /></el-icon>
          </router-link>
        </div>

        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="house in houseList" :key="house.id">
            <HouseCard :house="house" @click="goToDetail(house.id)" />
          </el-col>
        </el-row>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search, House, Check, Star, ArrowRight } from '@element-plus/icons-vue'
import { useHouseStore } from '@/stores/house'
import HouseCard from '@/components/HouseCard.vue'

const router = useRouter()
const houseStore = useHouseStore()

const searchKeyword = ref('')
const houseList = ref([])

const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({
      path: '/houses',
      query: { keyword: searchKeyword.value }
    })
  }
}

const goToDetail = (id) => {
  router.push(`/house/${id}`)
}

const loadHouses = async () => {
  await houseStore.fetchHouseList({ page: 1, size: 8 })
  houseList.value = houseStore.houseList
}

onMounted(() => {
  loadHouses()
})
</script>

<style scoped lang="scss">
.home-page {
  .banner {
    height: 500px;
    background: linear-gradient(rgba(0, 0, 0, 0.4), rgba(0, 0, 0, 0.4)),
                url('https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=1920') center/cover;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #fff;

    .banner-content {
      text-align: center;
      max-width: 700px;
      padding: 0 20px;

      h1 {
        font-size: 48px;
        margin-bottom: 20px;
        text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
      }

      p {
        font-size: 20px;
        margin-bottom: 30px;
        opacity: 0.9;
      }

      .search-box {
        :deep(.el-input__wrapper) {
          padding: 5px;
          border-radius: 8px;
        }

        :deep(.el-input__inner) {
          height: 50px;
          font-size: 16px;
        }

        :deep(.el-button) {
          height: 50px;
          padding: 0 30px;
          font-size: 16px;
        }
      }
    }
  }

  .features {
    padding: 60px 0;
    background-color: #fff;

    .container {
      max-width: 1200px;
      margin: 0 auto;
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 40px;
      padding: 0 20px;
    }

    .feature-item {
      text-align: center;
      padding: 30px;

      h3 {
        font-size: 20px;
        margin: 20px 0 10px;
        color: #303133;
      }

      p {
        color: #909399;
        line-height: 1.6;
      }
    }
  }

  .recommended-houses {
    padding: 60px 0;

    .container {
      max-width: 1200px;
      margin: 0 auto;
      padding: 0 20px;
    }

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 30px;

      h2 {
        font-size: 28px;
        color: #303133;
      }

      .more-link {
        color: #409EFF;
        text-decoration: none;
        display: flex;
        align-items: center;
        gap: 5px;

        &:hover {
          text-decoration: underline;
        }
      }
    }
  }
}
</style>

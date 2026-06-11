<template>
  <div class="house-detail-page">
    <div class="container">
      <!-- 返回按钮 -->
      <el-button class="back-btn" @click="$router.back()">
        <el-icon><ArrowLeft /></el-icon>返回
      </el-button>

      <div v-if="houseStore.currentHouse" class="house-detail">
        <!-- 图片区域 -->
        <div class="image-section">
          <el-image
            :src="houseStore.currentHouse.coverImage || '/images/default-house.jpg'"
            fit="cover"
            class="main-image"
          />
        </div>

        <!-- 基本信息 -->
        <div class="info-section">
          <div class="header">
            <h1>{{ houseStore.currentHouse.title }}</h1>
            <div class="actions">
              <el-button
                :type="isFavorited ? 'danger' : 'default'"
                @click="toggleFavorite"
              >
                <el-icon><Star /></el-icon>
                {{ isFavorited ? '已收藏' : '收藏' }}
              </el-button>
            </div>
          </div>

          <div class="price-info">
            <span class="total-price">{{ houseStore.currentHouse.totalPrice }}</span>
            <span class="unit">万</span>
            <span class="unit-price">{{ houseStore.currentHouse.unitPrice }}元/㎡</span>
          </div>

          <el-descriptions :column="2" border>
            <el-descriptions-item label="小区">
              {{ houseStore.currentHouse.community }}
            </el-descriptions-item>
            <el-descriptions-item label="区域">
              {{ houseStore.currentHouse.region }}
            </el-descriptions-item>
            <el-descriptions-item label="房型">
              {{ houseStore.currentHouse.houseType }}
            </el-descriptions-item>
            <el-descriptions-item label="面积">
              {{ houseStore.currentHouse.area }}㎡
            </el-descriptions-item>
            <el-descriptions-item label="楼层">
              {{ houseStore.currentHouse.floor }}/{{ houseStore.currentHouse.totalFloor }}层
            </el-descriptions-item>
            <el-descriptions-item label="朝向">
              {{ houseStore.currentHouse.orientation }}
            </el-descriptions-item>
            <el-descriptions-item label="装修">
              {{ houseStore.currentHouse.decoration }}
            </el-descriptions-item>
            <el-descriptions-item label="地址">
              {{ houseStore.currentHouse.address }}
            </el-descriptions-item>
          </el-descriptions>

          <div class="description">
            <h3>房源描述</h3>
            <p>{{ houseStore.currentHouse.description || '暂无描述' }}</p>
          </div>
        </div>
      </div>

      <el-skeleton v-else :rows="10" animated />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ArrowLeft, Star } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { useHouseStore } from '@/stores/house'
import { useFavoriteStore } from '@/stores/favorite'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const houseStore = useHouseStore()
const favoriteStore = useFavoriteStore()
const userStore = useUserStore()

const isFavorited = computed(() => {
  return favoriteStore.isFavorited(houseStore.currentHouse?.id)
})

const toggleFavorite = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  try {
    await favoriteStore.toggleFavorite(houseStore.currentHouse.id)
    ElMessage.success(isFavorited.value ? '收藏成功' : '取消收藏成功')
  } catch (error) {
    console.error('操作失败', error)
  }
}

onMounted(() => {
  const id = route.params.id
  if (id) {
    houseStore.fetchHouseDetail(id)
    if (userStore.isLoggedIn) {
      favoriteStore.fetchFavorites()
    }
  }
})
</script>

<style scoped lang="scss">
.house-detail-page {
  padding: 20px 0;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .back-btn {
    margin-bottom: 20px;
  }

  .house-detail {
    background-color: #fff;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    .image-section {
      height: 400px;

      .main-image {
        width: 100%;
        height: 100%;
      }
    }

    .info-section {
      padding: 30px;

      .header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;

        h1 {
          font-size: 24px;
          color: #303133;
        }
      }

      .price-info {
        margin-bottom: 30px;

        .total-price {
          font-size: 36px;
          color: #f56c6c;
          font-weight: bold;
        }

        .unit {
          font-size: 18px;
          color: #f56c6c;
          margin-left: 5px;
        }

        .unit-price {
          font-size: 16px;
          color: #909399;
          margin-left: 20px;
        }
      }

      .description {
        margin-top: 30px;

        h3 {
          font-size: 18px;
          margin-bottom: 15px;
          color: #303133;
        }

        p {
          color: #606266;
          line-height: 1.8;
        }
      }
    }
  }
}
</style>

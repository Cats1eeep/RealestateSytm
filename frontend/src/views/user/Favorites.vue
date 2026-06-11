<template>
  <div class="favorites-page">
    <div class="container">
      <h2 class="page-title">我的收藏</h2>

      <div class="favorites-list">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="item in favoriteStore.favoriteList" :key="item.id">
            <div class="favorite-card">
              <div class="image-wrapper" @click="goToDetail(item.houseId)">
                <el-image :src="item.coverImage || '/images/default-house.jpg'" fit="cover" />
              </div>
              <div class="info">
                <h3 @click="goToDetail(item.houseId)">{{ item.title }}</h3>
                <p class="location">{{ item.community }} · {{ item.region }}</p>
                <div class="tags">
                  <el-tag size="small">{{ item.houseType }}</el-tag>
                  <el-tag size="small" type="success">{{ item.area }}㎡</el-tag>
                </div>
                <div class="price-row">
                  <span class="price">{{ item.totalPrice }}万</span>
                  <el-button type="danger" size="small" @click="removeFavorite(item.houseId)">
                    取消收藏
                  </el-button>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>

        <el-empty v-if="!favoriteStore.loading && favoriteStore.favoriteList.length === 0" description="暂无收藏房源" />
      </div>

      <div class="pagination-wrapper" v-if="favoriteStore.pagination.total > 0">
        <el-pagination v-model:current-page="favoriteStore.pagination.page" :total="favoriteStore.pagination.total"
          :page-size="favoriteStore.pagination.size" layout="prev, pager, next" @current-change="handlePageChange" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useFavoriteStore } from '@/stores/favorite'

const router = useRouter()
const favoriteStore = useFavoriteStore()

const goToDetail = (houseId) => {
  router.push(`/house/${houseId}`)
}

const removeFavorite = async (houseId) => {
  try {
    await ElMessageBox.confirm('确定要取消收藏吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await favoriteStore.removeFavorite(houseId)
    ElMessage.success('已取消收藏')
  } catch {
    // 取消操作
  }
}

const handlePageChange = (page) => {
  favoriteStore.fetchFavorites({ page })
}

onMounted(() => {
  favoriteStore.fetchFavorites()
})
</script>

<style scoped lang="scss">
.favorites-page {
  padding: 20px 0;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .page-title {
    font-size: 24px;
    margin-bottom: 20px;
    color: #303133;
  }

  .favorite-card {
    background-color: #fff;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    margin-bottom: 20px;

    .image-wrapper {
      height: 180px;
      cursor: pointer;

      .el-image {
        width: 100%;
        height: 100%;
      }
    }

    .info {
      padding: 15px;

      h3 {
        font-size: 16px;
        margin-bottom: 8px;
        cursor: pointer;
        color: #303133;

        &:hover {
          color: #409EFF;
        }
      }

      .location {
        color: #909399;
        font-size: 14px;
        margin-bottom: 10px;
      }

      .tags {
        display: flex;
        gap: 8px;
        margin-bottom: 10px;
      }

      .price-row {
        display: flex;
        justify-content: space-between;
        align-items: center;

        .price {
          color: #f56c6c;
          font-size: 18px;
          font-weight: bold;
        }
      }
    }
  }

  .pagination-wrapper {
    display: flex;
    justify-content: center;
    margin-top: 30px;
  }
}
</style>

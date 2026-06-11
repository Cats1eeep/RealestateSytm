<template>
  <div class="dashboard-page">
    <h2>数据概览</h2>

    <el-row :gutter="20" class="stat-cards">
      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #409EFF;">
            <el-icon size="32" color="#fff"><User /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">总用户数</p>
            <p class="stat-value">{{ statistics.totalUsers }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #67C23A;">
            <el-icon size="32" color="#fff"><House /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">总房源数</p>
            <p class="stat-value">{{ statistics.totalHouses }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #E6A23C;">
            <el-icon size="32" color="#fff"><Star /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">总收藏数</p>
            <p class="stat-value">{{ statistics.totalFavorites }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #909399;">
            <el-icon size="32" color="#fff"><TrendCharts /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">今日新增用户</p>
            <p class="stat-value">{{ statistics.todayNewUsers }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #F56C6C;">
            <el-icon size="32" color="#fff"><Plus /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">今日新增房源</p>
            <p class="stat-value">{{ statistics.todayNewHouses }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="8">
        <el-card class="stat-card">
          <div class="stat-icon" style="background-color: #8E44AD;">
            <el-icon size="32" color="#fff"><Warning /></el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">待审核房源</p>
            <p class="stat-value">{{ statistics.pendingAuditHouses }}</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="quick-actions">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>快捷操作</span>
          </template>
          <div class="action-buttons">
            <el-button type="primary" @click="$router.push('/admin/houses')">
              <el-icon><Plus /></el-icon>新增房源
            </el-button>
            <el-button type="warning" @click="$router.push('/admin/audit')">
              <el-icon><Check /></el-icon>房源审核
            </el-button>
            <el-button type="success" @click="$router.push('/admin/users')">
              <el-icon><User /></el-icon>用户管理
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { User, House, Star, TrendCharts, Plus, Warning, Check } from '@element-plus/icons-vue'
import { getStatisticsApi } from '@/api/admin'

const statistics = ref({
  totalUsers: 0,
  totalHouses: 0,
  totalFavorites: 0,
  todayNewUsers: 0,
  todayNewHouses: 0,
  pendingAuditHouses: 0
})

onMounted(async () => {
  try {
    const res = await getStatisticsApi()
    statistics.value = res.data
  } catch (error) {
    console.error('获取统计数据失败', error)
  }
})
</script>

<style scoped lang="scss">
.dashboard-page {
  h2 {
    margin-bottom: 20px;
    color: #303133;
  }

  .stat-cards {
    margin-bottom: 20px;

    .stat-card {
      display: flex;
      align-items: center;
      padding: 10px;
      margin-bottom: 20px;

      .stat-icon {
        width: 64px;
        height: 64px;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: 15px;
      }

      .stat-info {
        .stat-label {
          color: #909399;
          font-size: 14px;
          margin-bottom: 5px;
        }

        .stat-value {
          color: #303133;
          font-size: 28px;
          font-weight: bold;
        }
      }
    }
  }

  .quick-actions {
    .action-buttons {
      display: flex;
      gap: 15px;
    }
  }
}
</style>

<template>
  <div class="statistics-page">
    <h2>数据统计</h2>

    <el-row :gutter="20" class="stat-cards">
      <el-col :xs="24" :sm="12" :lg="8" v-for="(item, index) in statItems" :key="index">
        <el-card class="stat-card">
          <div class="stat-icon" :style="{ backgroundColor: item.color }">
            <el-icon size="32" color="#fff">
              <component :is="item.icon" />
            </el-icon>
          </div>
          <div class="stat-info">
            <p class="stat-label">{{ item.label }}</p>
            <p class="stat-value">{{ item.value }}</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="chart-card">
      <template #header>
        <span>数据趋势</span>
      </template>
      <div class="chart-placeholder">
        <el-empty description="图表功能待实现" />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { User, House, Star, TrendCharts, Plus, Warning } from '@element-plus/icons-vue'
import { getStatisticsApi } from '@/api/admin'

const statistics = ref({
  totalUsers: 0,
  totalHouses: 0,
  totalFavorites: 0,
  todayNewUsers: 0,
  todayNewHouses: 0,
  pendingAuditHouses: 0
})

const statItems = ref([
  { label: '总用户数', value: 0, icon: 'User', color: '#409EFF' },
  { label: '总房源数', value: 0, icon: 'House', color: '#67C23A' },
  { label: '总收藏数', value: 0, icon: 'Star', color: '#E6A23C' },
  { label: '今日新增用户', value: 0, icon: 'TrendCharts', color: '#909399' },
  { label: '今日新增房源', value: 0, icon: 'Plus', color: '#F56C6C' },
  { label: '待审核房源', value: 0, icon: 'Warning', color: '#8E44AD' }
])

onMounted(async () => {
  try {
    const res = await getStatisticsApi()
    statistics.value = res.data
    statItems.value[0].value = res.data.totalUsers
    statItems.value[1].value = res.data.totalHouses
    statItems.value[2].value = res.data.totalFavorites
    statItems.value[3].value = res.data.todayNewUsers
    statItems.value[4].value = res.data.todayNewHouses
    statItems.value[5].value = res.data.pendingAuditHouses
  } catch (error) {
    console.error('获取统计数据失败', error)
  }
})
</script>

<style scoped lang="scss">
.statistics-page {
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

  .chart-card {
    .chart-placeholder {
      height: 300px;
      display: flex;
      align-items: center;
      justify-content: center;
    }
  }
}
</style>

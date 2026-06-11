<template>
  <div class="audit-page">
    <h2>房源审核</h2>

    <el-card>
      <el-table :data="houseList" v-loading="loading" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="标题" show-overflow-tooltip />
        <el-table-column prop="community" label="小区" />
        <el-table-column prop="region" label="区域" />
        <el-table-column prop="totalPrice" label="总价(万)" width="100" />
        <el-table-column prop="auditStatus" label="审核状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getAuditStatusType(row.auditStatus)">
              {{ getAuditStatusText(row.auditStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="提交时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="success" size="small" @click="handleAudit(row, 1)" :disabled="row.auditStatus === 1">
              通过
            </el-button>
            <el-button type="danger" size="small" @click="handleAudit(row, 2)" :disabled="row.auditStatus === 2">
              驳回
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          layout="total, prev, pager, next"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 审核对话框 -->
    <el-dialog v-model="auditDialogVisible" :title="auditTitle" width="500px">
      <el-form :model="auditForm" label-width="80px">
        <el-form-item label="房源标题">
          <span>{{ auditForm.title }}</span>
        </el-form-item>
        <el-form-item label="审核结果">
          <el-tag :type="auditForm.auditStatus === 1 ? 'success' : 'danger'">
            {{ auditForm.auditStatus === 1 ? '通过' : '驳回' }}
          </el-tag>
        </el-form-item>
        <el-form-item label="驳回原因" v-if="auditForm.auditStatus === 2">
          <el-input v-model="auditForm.rejectReason" type="textarea" :rows="3" placeholder="请输入驳回原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="auditDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitAudit" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getAdminHousesApi, auditHouseApi } from '@/api/admin'

const loading = ref(false)
const houseList = ref([])
const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const auditDialogVisible = ref(false)
const auditTitle = ref('审核房源')
const submitting = ref(false)

const auditForm = reactive({
  houseId: null,
  title: '',
  auditStatus: 1,
  rejectReason: ''
})

const getAuditStatusType = (status) => {
  const types = { 0: 'warning', 1: 'success', 2: 'danger' }
  return types[status] || 'info'
}

const getAuditStatusText = (status) => {
  const texts = { 0: '待审核', 1: '已通过', 2: '已驳回' }
  return texts[status] || '未知'
}

const loadHouses = async () => {
  loading.value = true
  try {
    const res = await getAdminHousesApi({
      page: pagination.page,
      size: pagination.size,
      auditStatus: 0
    })
    houseList.value = res.data.list
    pagination.total = res.data.total
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page) => {
  pagination.page = page
  loadHouses()
}

const handleAudit = (row, status) => {
  auditForm.houseId = row.id
  auditForm.title = row.title
  auditForm.auditStatus = status
  auditForm.rejectReason = ''
  auditTitle.value = status === 1 ? '审核通过' : '审核驳回'
  auditDialogVisible.value = true
}

const submitAudit = async () => {
  if (auditForm.auditStatus === 2 && !auditForm.rejectReason.trim()) {
    ElMessage.warning('请输入驳回原因')
    return
  }

  submitting.value = true
  try {
    await auditHouseApi({
      houseId: auditForm.houseId,
      auditStatus: auditForm.auditStatus,
      rejectReason: auditForm.rejectReason
    })
    ElMessage.success('审核成功')
    auditDialogVisible.value = false
    loadHouses()
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  loadHouses()
})
</script>

<style scoped lang="scss">
.audit-page {
  h2 {
    margin-bottom: 20px;
    color: #303133;
  }

  .pagination-wrapper {
    display: flex;
    justify-content: flex-end;
    margin-top: 20px;
  }
}
</style>

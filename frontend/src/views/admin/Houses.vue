<template>
  <div class="houses-page">
    <h2>房源管理</h2>

    <el-card>
      <template #header>
        <div class="card-header">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索房源标题"
            style="width: 300px"
            clearable
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button @click="handleSearch">
                <el-icon><Search /></el-icon>
              </el-button>
            </template>
          </el-input>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>新增房源
          </el-button>
        </div>
      </template>

      <el-table :data="houseList" v-loading="loading" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="标题" show-overflow-tooltip />
        <el-table-column prop="community" label="小区" />
        <el-table-column prop="region" label="区域" />
        <el-table-column prop="totalPrice" label="总价(万)" width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">
              {{ row.status === 1 ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="auditStatus" label="审核状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getAuditStatusType(row.auditStatus)">
              {{ getAuditStatusText(row.auditStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="700px">
      <el-form :model="houseForm" :rules="houseRules" ref="houseFormRef" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="houseForm.title" placeholder="请输入房源标题" />
        </el-form-item>
        <el-form-item label="小区" prop="community">
          <el-input v-model="houseForm.community" placeholder="请输入小区名称" />
        </el-form-item>
        <el-form-item label="区域" prop="region">
          <el-select v-model="houseForm.region" placeholder="选择区域" style="width: 100%">
            <el-option v-for="item in regionOptions" :key="item" :label="item" :value="item" />
          </el-select>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="houseForm.address" placeholder="请输入详细地址" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="房型" prop="houseType">
              <el-input v-model="houseForm.houseType" placeholder="如：三室两厅" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="面积" prop="area">
              <el-input-number v-model="houseForm.area" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="总价(万)" prop="totalPrice">
              <el-input-number v-model="houseForm.totalPrice" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="楼层" prop="floor">
              <el-input-number v-model="houseForm.floor" :min="1" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="描述" prop="description">
          <el-input v-model="houseForm.description" type="textarea" :rows="4" placeholder="请输入房源描述" />
        </el-form-item>
        <el-form-item label="封面图片">
          <el-upload
            class="avatar-uploader"
            action="/api/file/upload"
            :show-file-list="false"
            :on-success="handleImageSuccess"
            :before-upload="beforeImageUpload"
            accept="image/*"
          >
            <img v-if="houseForm.coverImage" :src="houseForm.coverImage" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
          <div v-if="houseForm.coverImage" class="image-actions">
            <el-button type="danger" link size="small" @click="removeImage">
              <el-icon><Delete /></el-icon>删除图片
            </el-button>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Plus, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAdminHousesApi, createHouseApi, updateHouseApi, deleteHouseApi } from '@/api/house'

const loading = ref(false)
const searchKeyword = ref('')
const houseList = ref([])
const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const dialogVisible = ref(false)
const dialogTitle = ref('新增房源')
const submitting = ref(false)
const houseFormRef = ref(null)
const isEdit = ref(false)

const houseForm = reactive({
  id: null,
  title: '',
  community: '',
  region: '',
  address: '',
  houseType: '',
  area: null,
  totalPrice: null,
  floor: null,
  totalFloor: null,
  orientation: '',
  decoration: '',
  description: '',
  coverImage: ''
})

const houseRules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }]
}

const regionOptions = ['和平区', '河东区', '河西区', '南开区', '河北区', '红桥区', '东丽区', '西青区', '津南区', '北辰区', '武清区', '宝坻区', '滨海新区', '宁河区', '静海区', '蓟州区']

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
      title: searchKeyword.value
    })
    houseList.value = res.data.list
    pagination.total = res.data.total
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.page = 1
  loadHouses()
}

const handlePageChange = (page) => {
  pagination.page = page
  loadHouses()
}

const handleSizeChange = (size) => {
  pagination.size = size
  pagination.page = 1
  loadHouses()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增房源'
  Object.keys(houseForm).forEach(key => {
    houseForm[key] = key === 'id' ? null : ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑房源'
  Object.assign(houseForm, row)
  dialogVisible.value = true
}

const handleSubmit = async () => {
  const valid = await houseFormRef.value.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    if (isEdit.value) {
      await updateHouseApi(houseForm)
      ElMessage.success('修改成功')
    } else {
      await createHouseApi(houseForm)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadHouses()
  } finally {
    submitting.value = false
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除房源 "${row.title}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteHouseApi(row.id)
    ElMessage.success('删除成功')
    loadHouses()
  } catch {
    // 取消删除
  }
}

// 图片上传相关方法
const handleImageSuccess = (response) => {
  if (response.code === 200) {
    houseForm.coverImage = response.data
    ElMessage.success('图片上传成功')
  } else {
    ElMessage.error(response.message || '图片上传失败')
  }
}

const beforeImageUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!isImage) {
    ElMessage.error('只能上传图片文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('图片大小不能超过 10MB!')
    return false
  }
  return true
}

const removeImage = () => {
  houseForm.coverImage = ''
  ElMessage.success('图片已删除')
}

onMounted(() => {
  loadHouses()
})
</script>

<style scoped lang="scss">
.houses-page {
  h2 {
    margin-bottom: 20px;
    color: #303133;
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .pagination-wrapper {
    display: flex;
    justify-content: flex-end;
    margin-top: 20px;
  }

  // 图片上传样式
  .avatar-uploader {
    :deep(.el-upload) {
      border: 1px dashed var(--el-border-color);
      border-radius: 6px;
      cursor: pointer;
      position: relative;
      overflow: hidden;
      transition: var(--el-transition-duration-fast);

      &:hover {
        border-color: var(--el-color-primary);
      }
    }
  }

  .avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 178px;
    height: 178px;
    text-align: center;
    line-height: 178px;
  }

  .avatar {
    width: 178px;
    height: 178px;
    display: block;
    object-fit: cover;
  }

  .image-actions {
    margin-top: 8px;
  }
}
</style>

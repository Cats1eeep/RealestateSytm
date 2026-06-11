<template>
  <div class="house-card" @click="$emit('click')">
    <div class="image-wrapper">
      <el-image
        :src="house.coverImage || '/images/default-house.jpg'"
        fit="cover"
        class="house-image"
      />
      <div class="price-tag">
        <span class="price">{{ formatPrice(house.totalPrice) }}</span>
        <span class="unit">万</span>
      </div>
    </div>
    <div class="house-info">
      <h3 class="title">{{ house.title }}</h3>
      <div class="location">
        <el-icon><Location /></el-icon>
        <span>{{ house.community }} · {{ house.region }}</span>
      </div>
      <div class="tags">
        <el-tag size="small">{{ house.houseType }}</el-tag>
        <el-tag size="small" type="success">{{ house.area }}㎡</el-tag>
        <el-tag size="small" type="warning">{{ house.orientation }}</el-tag>
      </div>
      <div class="price-info">
        <span class="unit-price">{{ formatUnitPrice(house.unitPrice) }}元/㎡</span>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  house: {
    type: Object,
    required: true
  }
})

defineEmits(['click'])

const formatPrice = (price) => {
  if (!price) return '0'
  return price.toFixed(0)
}

const formatUnitPrice = (price) => {
  if (!price) return '0'
  return price.toFixed(0)
}
</script>

<style scoped lang="scss">
.house-card {
  background-color: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;

  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
  }

  .image-wrapper {
    position: relative;
    height: 200px;

    .house-image {
      width: 100%;
      height: 100%;
    }

    .price-tag {
      position: absolute;
      bottom: 10px;
      left: 10px;
      background: linear-gradient(135deg, #ff6b6b, #ee5a5a);
      color: #fff;
      padding: 5px 12px;
      border-radius: 4px;
      font-weight: bold;

      .price {
        font-size: 20px;
      }

      .unit {
        font-size: 14px;
        margin-left: 2px;
      }
    }
  }

  .house-info {
    padding: 15px;

    .title {
      font-size: 16px;
      font-weight: bold;
      color: #303133;
      margin-bottom: 10px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }

    .location {
      display: flex;
      align-items: center;
      color: #909399;
      font-size: 14px;
      margin-bottom: 10px;

      .el-icon {
        margin-right: 5px;
      }
    }

    .tags {
      display: flex;
      gap: 8px;
      margin-bottom: 10px;
    }

    .price-info {
      .unit-price {
        color: #909399;
        font-size: 13px;
      }
    }
  }
}
</style>

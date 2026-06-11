<template>
  <div class="not-found">
    <div class="content">
      <h1>404</h1>
      <p>抱歉，您访问的页面不存在</p>
      <el-button type="primary" @click="$router.push('/')">返回首页</el-button>
    </div>
  </div>
</template>

<style scoped lang="scss">
.not-found {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;

  .content {
    text-align: center;

    h1 {
      font-size: 120px;
      color: #409EFF;
      margin-bottom: 20px;
    }

    p {
      font-size: 20px;
      color: #606266;
      margin-bottom: 30px;
    }
  }
}
</style>

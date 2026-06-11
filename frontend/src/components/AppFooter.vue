<template>
  <footer class="app-footer">
    <div class="container">
      <div class="footer-content">
        <div class="footer-section">
          <h4>关于我们</h4>
          <p>房产销售管理系统是一个专业的房产交易平台，为用户提供优质的房源信息。</p>
        </div>
        <div class="footer-section">
          <h4>联系方式</h4>
          <p>电话：400-123-4567</p>
          <p>邮箱：contact@realestate.com</p>
        </div>
        <div class="footer-section">
          <h4>快速链接</h4>
          <router-link to="/">首页</router-link>
          <router-link to="/houses">房源</router-link>
        </div>
      </div>
      <div class="footer-bottom">
        <p>&copy; 2026 房产销售管理系统. All rights reserved.</p>
      </div>
    </div>
  </footer>
</template>

<style scoped lang="scss">
.app-footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 40px 0 20px;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .footer-content {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 40px;
    margin-bottom: 30px;

    .footer-section {
      h4 {
        font-size: 18px;
        margin-bottom: 15px;
        color: #409EFF;
      }

      p {
        color: #bfcbd9;
        line-height: 1.8;
        margin: 5px 0;
      }

      a {
        display: block;
        color: #bfcbd9;
        text-decoration: none;
        margin: 8px 0;
        transition: color 0.3s;

        &:hover {
          color: #409EFF;
        }
      }
    }
  }

  .footer-bottom {
    border-top: 1px solid #34495e;
    padding-top: 20px;
    text-align: center;
    color: #95a5a6;
  }
}
</style>

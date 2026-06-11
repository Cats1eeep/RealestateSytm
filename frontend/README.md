# 房产销售管理系统 - 前端项目

## 项目简介

房产销售管理系统前端项目，基于 Vue 3 + Vite + Element Plus 构建。

## 技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Vite** - 下一代前端构建工具
- **Vue Router** - 官方路由管理器
- **Pinia** - 状态管理库
- **Element Plus** - UI 组件库
- **Axios** - HTTP 客户端
- **SCSS** - CSS 预处理器

## 项目结构

```
frontend/
├── public/                 # 静态资源
├── src/
│   ├── api/               # API 接口封装
│   │   ├── user.js        # 用户相关接口
│   │   ├── house.js       # 房源相关接口
│   │   ├── favorite.js    # 收藏相关接口
│   │   └── admin.js       # 管理端接口
│   ├── assets/            # 静态资源
│   │   └── styles/        # 全局样式
│   ├── components/        # 公共组件
│   │   ├── AppHeader.vue  # 顶部导航
│   │   ├── AppFooter.vue  # 底部信息
│   │   └── HouseCard.vue  # 房源卡片
│   ├── layouts/           # 布局组件
│   │   ├── MainLayout.vue # 用户端布局
│   │   └── AdminLayout.vue# 管理端布局
│   ├── router/            # 路由配置
│   │   └── index.js       # 路由主配置
│   ├── stores/            # Pinia 状态管理
│   │   ├── user.js        # 用户状态
│   │   ├── house.js       # 房源状态
│   │   └── favorite.js    # 收藏状态
│   ├── utils/             # 工具函数
│   │   └── request.js     # Axios 封装
│   ├── views/             # 页面视图
│   │   ├── user/          # 用户端页面
│   │   │   ├── Login.vue      # 登录
│   │   │   ├── Register.vue   # 注册
│   │   │   ├── Home.vue       # 首页
│   │   │   ├── HouseList.vue  # 房源列表
│   │   │   ├── HouseDetail.vue# 房源详情
│   │   │   ├── Favorites.vue  # 我的收藏
│   │   │   └── Profile.vue    # 个人中心
│   │   └── admin/         # 管理端页面
│   │       ├── Login.vue      # 管理员登录
│   │       ├── Dashboard.vue  # 数据概览
│   │       ├── Users.vue      # 用户管理
│   │       ├── Houses.vue     # 房源管理
│   │       ├── Audit.vue      # 房源审核
│   │       └── Statistics.vue # 数据统计
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html             # HTML 模板
├── package.json           # 依赖配置
└── vite.config.js         # Vite 配置
```

## 安装依赖

```bash
npm install
```

## 开发环境运行

```bash
npm run dev
```

启动后访问 http://localhost:3000

## 生产环境构建

```bash
npm run build
```

构建后的文件位于 `dist` 目录

## 代码规范检查

```bash
npm run lint
```

## 页面路由

### 用户端

| 路由 | 页面 | 权限 |
|------|------|------|
| `/` | 首页 | 公开 |
| `/login` | 登录 | 公开 |
| `/register` | 注册 | 公开 |
| `/houses` | 房源列表 | 公开 |
| `/house/:id` | 房源详情 | 公开 |
| `/favorites` | 我的收藏 | 需登录 |
| `/profile` | 个人中心 | 需登录 |

### 管理端

| 路由 | 页面 | 权限 |
|------|------|------|
| `/admin/login` | 管理员登录 | 公开 |
| `/admin` | Dashboard | 需管理员权限 |
| `/admin/users` | 用户管理 | 需管理员权限 |
| `/admin/houses` | 房源管理 | 需管理员权限 |
| `/admin/audit` | 房源审核 | 需管理员权限 |
| `/admin/statistics` | 数据统计 | 需管理员权限 |

## API 接口配置

后端 API 地址在 `vite.config.js` 中配置：

```javascript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true
    }
  }
}
```

## 默认账号

### 管理员账号
- 用户名：admin
- 密码：admin123

### 普通用户账号
- 用户名：user
- 密码：user123

## 开发注意事项

1. **组件开发**：使用 Composition API + `<script setup>` 语法
2. **状态管理**：使用 Pinia 进行状态管理，避免使用 Options API
3. **样式规范**：使用 SCSS，变量定义在 `assets/styles/variables.scss`
4. **接口调用**：统一使用 `utils/request.js` 封装的 axios 实例
5. **路由跳转**：使用 `vue-router` 的组合式 API

## 浏览器支持

- Chrome >= 80
- Firefox >= 75
- Safari >= 13
- Edge >= 80

## 常见问题

### 1. 安装依赖失败
```bash
# 使用淘宝镜像
npm config set registry https://registry.npmmirror.com
npm install
```

### 2. 端口被占用
修改 `vite.config.js` 中的 `server.port`

### 3. 后端接口不通
检查后端服务是否启动，以及 `vite.config.js` 中的代理配置

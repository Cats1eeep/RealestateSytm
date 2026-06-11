import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

// 用户端布局
import MainLayout from '@/layouts/MainLayout.vue'

// 用户端页面
import Login from '@/views/user/Login.vue'
import Register from '@/views/user/Register.vue'
import Home from '@/views/user/Home.vue'
import HouseList from '@/views/user/HouseList.vue'
import HouseDetail from '@/views/user/HouseDetail.vue'
import Favorites from '@/views/user/Favorites.vue'
import Profile from '@/views/user/Profile.vue'

// 管理端布局
import AdminLayout from '@/layouts/AdminLayout.vue'

// 管理端页面
import AdminLogin from '@/views/admin/Login.vue'
import Dashboard from '@/views/admin/Dashboard.vue'
import Users from '@/views/admin/Users.vue'
import Houses from '@/views/admin/Houses.vue'
import Audit from '@/views/admin/Audit.vue'
import Statistics from '@/views/admin/Statistics.vue'

const routes = [
  // 用户端 - 公开页面
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: { public: true, title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: Register,
    meta: { public: true, title: '注册' }
  },
  // 用户端 - 主布局
  {
    path: '/',
    component: MainLayout,
    children: [
      {
        path: '',
        name: 'Home',
        component: Home,
        meta: { title: '首页' }
      },
      {
        path: 'houses',
        name: 'HouseList',
        component: HouseList,
        meta: { title: '房源列表' }
      },
      {
        path: 'house/:id',
        name: 'HouseDetail',
        component: HouseDetail,
        meta: { title: '房源详情' }
      },
      {
        path: 'favorites',
        name: 'Favorites',
        component: Favorites,
        meta: { title: '我的收藏', requireAuth: true }
      },
      {
        path: 'profile',
        name: 'Profile',
        component: Profile,
        meta: { title: '个人中心', requireAuth: true }
      }
    ]
  },
  // 管理端 - 登录
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: AdminLogin,
    meta: { public: true, title: '管理员登录' }
  },
  // 管理端 - 主布局
  {
    path: '/admin',
    component: AdminLayout,
    meta: { requireAdmin: true },
    children: [
      {
        path: '',
        name: 'AdminDashboard',
        component: Dashboard,
        meta: { title: 'Dashboard', icon: 'Dashboard' }
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: Users,
        meta: { title: '用户管理', icon: 'User' }
      },
      {
        path: 'houses',
        name: 'AdminHouses',
        component: Houses,
        meta: { title: '房源管理', icon: 'House' }
      },
      {
        path: 'audit',
        name: 'AdminAudit',
        component: Audit,
        meta: { title: '房源审核', icon: 'Check' }
      },
      {
        path: 'statistics',
        name: 'AdminStatistics',
        component: Statistics,
        meta: { title: '数据统计', icon: 'TrendCharts' }
      }
    ]
  },
  // 404页面
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFound.vue'),
    meta: { title: '页面不存在' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

// 路由守卫
router.beforeEach(async (to, from, next) => {
  const userStore = useUserStore()

  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 房产销售管理系统` : '房产销售管理系统'

  // 公开页面直接放行
  if (to.meta.public) {
    next()
    return
  }

  // 检查登录状态
  if (!userStore.isLoggedIn && localStorage.getItem('token')) {
    try {
      await userStore.fetchUserInfo()
    } catch {
      // 获取用户信息失败，清除token
      localStorage.removeItem('token')
    }
  }

  // 需要管理员权限
  if (to.meta.requireAdmin) {
    if (!userStore.isLoggedIn) {
      ElMessage.warning('请先登录')
      next('/admin/login?redirect=' + to.path)
    } else if (!userStore.isAdmin) {
      ElMessage.error('无权限访问')
      next('/')
    } else {
      next()
    }
    return
  }

  // 需要登录
  if (to.meta.requireAuth && !userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    next('/login?redirect=' + to.path)
    return
  }

  next()
})

export default router

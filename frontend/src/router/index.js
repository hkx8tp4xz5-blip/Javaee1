import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: { title: '首页' }
  },
  {
    path: '/about',
    name: 'About',
    component: () => import('../views/About.vue'),
    meta: { title: '学院概况' }
  },
  {
    path: '/faculty',
    name: 'Faculty',
    component: () => import('../views/Faculty.vue'),
    meta: { title: '师资队伍' }
  },
  {
    path: '/news',
    name: 'News',
    component: () => import('../views/News.vue'),
    meta: { title: '通知公告' }
  },
  {
    path: '/news/:id',
    name: 'NewsDetail',
    component: () => import('../views/NewsDetail.vue'),
    meta: { title: '新闻详情' }
  },
  {
    path: '/contact',
    name: 'Contact',
    component: () => import('../views/Contact.vue'),
    meta: { title: '联系我们' }
  },
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('../views/admin/Login.vue'),
    meta: { title: '管理员登录' }
  },
  {
    path: '/admin',
    component: () => import('../views/admin/AdminLayout.vue'),
    meta: { requiresAuth: true },
    redirect: '/admin/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'DashBoard',
        component: () => import('../views/admin/DashBoard.vue'),
        meta: { title: '控制台' }
      },
      {
        path: 'news',
        name: 'NewsManage',
        component: () => import('../views/admin/NewsManage.vue'),
        meta: { title: '新闻管理' }
      },
      {
        path: 'teachers',
        name: 'TeacherManage',
        component: () => import('../views/admin/TeacherManage.vue'),
        meta: { title: '教师管理' }
      },
      {
        path: 'about',
        name: 'AboutEdit',
        component: () => import('../views/admin/AboutEdit.vue'),
        meta: { title: '学院简介编辑' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 导航守卫：检查 requiresAuth 和 token
router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = to.meta.title + ' - 智慧理院'
  }

  // 检查是否需要认证
  if (to.matched.some(record => record.meta.requiresAuth)) {
    const token = localStorage.getItem('token')
    if (!token) {
      // 未登录，重定向到登录页
      next({ name: 'AdminLogin', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router

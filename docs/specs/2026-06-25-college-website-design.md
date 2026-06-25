# "智慧理院·焕新启航"——学院官网优化 设计文档

## 项目概述

基于 SpringBoot + MyBatis + Vue3 的桂林航天工业学院理学院官网优化开发。采用前后端分离架构，RESTful API 通信。

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端框架 | SpringBoot 2.x + MyBatis |
| 数据库 | MySQL 5.7+ |
| 前端框架 | Vue 3 + Vite |
| UI 组件库 | Element Plus |
| 构建工具 | Maven (后端) / npm (前端) |
| IDE | IntelliJ IDEA |
| JDK | JDK 11+ |

## 页面清单（6个）

| # | 页面 | 路由 | 功能 |
|---|---|---|---|
| 1 | 首页 | `/` | Banner轮播、最新新闻、通知公告预览、底部信息 |
| 2 | 学院概况 | `/about` | 学院简介文字展示 |
| 3 | 师资队伍 | `/faculty` | 教师卡片网格展示 |
| 4 | 通知公告 | `/news` | 新闻列表（分页）+ 详情页 `/news/:id` |
| 5 | 后台管理 | `/admin/*` | 登录、新闻CRUD、教师CRUD |
| 6 | 联系我们 | `/contact` | 地址、电话、邮箱展示 |

## 视觉风格

- **调性**：现代简约 · 科技蓝
- **主色**：`#1a73e8`（科技蓝）
- **辅色**：`#f0f4ff`（浅蓝背景）
- **字体**：无衬线系统字体，干净利落
- **设计语言**：卡片化、圆角、大面积留白

## 数据库设计（4张表）

### 1. `user` — 管理员
```sql
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 2. `news` — 新闻公告
```sql
CREATE TABLE news (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    summary VARCHAR(500),
    content TEXT,
    cover_url VARCHAR(500),
    category VARCHAR(50) DEFAULT '学院新闻',
    is_published TINYINT(1) DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 3. `teacher` — 教师信息
```sql
CREATE TABLE teacher (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    title VARCHAR(100),
    photo_url VARCHAR(500),
    intro TEXT,
    research_area VARCHAR(500),
    sort_order INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 4. `about` — 学院简介（单行配置）
```sql
CREATE TABLE about (
    id INT PRIMARY KEY AUTO_INCREMENT,
    content TEXT NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

## RESTful API 设计

| 方法 | 路径 | 说明 | 权限 |
|---|---|---|---|
| POST | `/api/user/login` | 登录 | 公开 |
| GET | `/api/news` | 新闻分页列表 | 公开 |
| GET | `/api/news/{id}` | 新闻详情 | 公开 |
| GET | `/api/news/latest` | 最新新闻(TOP 5) | 公开 |
| POST | `/api/news` | 新增新闻 | 需登录 |
| PUT | `/api/news/{id}` | 修改新闻 | 需登录 |
| DELETE | `/api/news/{id}` | 删除新闻 | 需登录 |
| GET | `/api/teacher` | 教师列表 | 公开 |
| POST | `/api/teacher` | 新增教师 | 需登录 |
| PUT | `/api/teacher/{id}` | 修改教师 | 需登录 |
| DELETE | `/api/teacher/{id}` | 删除教师 | 需登录 |
| GET | `/api/about` | 获取学院简介 | 公开 |
| PUT | `/api/about` | 更新学院简介 | 需登录 |

## 项目结构

```
📁 智慧理院官网优化/
├── backend/                    # SpringBoot 后端
│   ├── src/main/java/com/college/
│   │   ├── controller/        # 控制器层
│   │   ├── service/           # 业务逻辑
│   │   ├── mapper/            # MyBatis Mapper
│   │   ├── entity/            # 实体类
│   │   ├── dto/               # 数据传输对象
│   │   ├── config/            # 配置类（CORS、拦截器等）
│   │   └── CollegeApplication.java
│   ├── src/main/resources/
│   │   ├── mapper/            # XML映射文件
│   │   └── application.yml
│   └── pom.xml
├── frontend/                   # Vue3 前端
│   ├── src/
│   │   ├── views/             # 页面组件
│   │   ├── components/        # 公共组件
│   │   ├── router/            # 路由
│   │   ├── api/               # API调用
│   │   ├── store/             # 状态管理
│   │   └── App.vue
│   └── package.json
└── docs/                       # 文档
    └── specs/2026-06-25-college-website-design.md
```

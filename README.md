
>初始账密：
>
>游客账号：guest 123456
>
>Root管理员账号(查看未开发完内容)：leon   1234
>
>数据库账密请在配置文件查看



# OCM猫咪管理系统

## 项目简介

OCM猫咪管理系统是一个前后端分离的后台管理系统，主要用于猫咪相关数据的管理与统计。系统采用Spring Boot + Vue3技术栈实现，提供了完善的权限管理、数据统计、猫咪信息管理等功能。

## 技术栈

### 后端技术
- **框架**：Spring Boot 2.7.x
- **数据库**：MySQL
- **ORM框架**：MyBatis-Plus
- **安全框架**：JWT（JSON Web Token）
- **缓存**：Redis
- **API文档**：Swagger（OpenAPI）

### 前端技术
- **框架**：Vue3
- **构建工具**：Vite
- **状态管理**：Pinia
- **路由**：Vue Router
- **UI组件**：自定义组件
- **图表**：ECharts
- **HTTP客户端**：Axios

## 项目结构

```
ocm-management/
├── OCM-backend/                 # 后端项目
│   ├── src/main/java/com/heima/ocmcatmanagement/
│   │   ├── annotation/         # 自定义注解
│   │   ├── config/             # 配置类
│   │   ├── constant/           # 常量定义
│   │   ├── controller/         # 控制器层
│   │   ├── domain/             # 数据传输对象和视图对象
│   │   ├── entity/             # 实体类
│   │   ├── exception/          # 异常处理
│   │   ├── interceptor/        # 拦截器
│   │   ├── mapper/             # 数据访问层
│   │   ├── service/            # 业务逻辑层
│   │   └── utils/              # 工具类
│   └── src/main/resources/     # 配置文件
│
└── OCM-frontend/               # 前端项目
    ├── public/                 # 静态资源
    └── src/
        ├── api/               # API接口
        ├── assets/            # 资源文件
        ├── axios.js           # Axios配置
        ├── components/        # 公共组件
        ├── composables/       # 组合式函数
        ├── directives/        # 自定义指令
        ├── layout/            # 布局组件
        ├── pages/             # 页面组件
        ├── permission/        # 权限相关
        ├── pinia/             # 状态管理
        ├── router/            # 路由配置
        └── utils/             # 工具函数
```

## 核心功能

### 1. 管理员管理
- 管理员登录/登出
- 密码修改
- 管理员列表查询
- 管理员增删改查
- 管理员状态管理

### 2. 猫咪管理
- 普通猫咪信息管理
- 稀有猫咪信息管理
- 猫咪添加、编辑、删除

### 3. 图片管理
- 图片分类管理
- 图片增删改查
- 图片上传

### 4. 公告管理
- 公告列表查询
- 公告发布与修改
- 公告删除

### 5. 系统配置
- 菜单管理
- 角色管理
- 权限管理
- 动态权限同步

### 6. 数据统计
- 总览数据统计
- 图表数据展示
- 详细卡片统计

## 快速开始

### 环境要求
- JDK 1.8+
- Node.js 16+
- MySQL 5.7+
- Redis 6+

### 后端配置

1. 修改 `OCM-backend/src/main/resources/application-dev.yml` 配置文件
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/your_database
    username: your_username
    password: your_password
  redis:
    host: localhost
    port: 6379

ocm:
  jwt:
    secret: your_jwt_secret
    expiration: 86400000
```

2. 启动应用
```bash
cd OCM-backend
mvn spring-boot:run
```

### 前端配置

1. 安装依赖
```bash
cd OCM-frontend
npm install
```

2. 启动开发服务器
```bash
npm run dev
```

## API文档

启动后端服务后，可通过以下地址访问Swagger API文档：
```
http://localhost:8080/swagger-ui.html
```

## 权限说明

系统采用基于角色的访问控制（RBAC）模型，包含以下权限等级：
- **Level 0**：基础权限，所有管理员均可访问
- **Level 1**：普通管理权限
- **Level 2**：高级管理权限

## 许可证

本项目仅供学习和研究使用。
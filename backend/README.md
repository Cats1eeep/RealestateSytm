# 房产销售管理系统 - 后端项目

## 项目简介

基于 Spring Boot 3.x + MyBatis + MySQL 的房产销售管理系统后端。

## 技术栈

- **Spring Boot 3.2.0** - 应用框架
- **Spring MVC** - Web框架
- **MyBatis 3.0.3** - ORM框架
- **MySQL 8** - 数据库
- **Druid 1.2.20** - 连接池
- **Lombok** - 代码简化
- **Validation** - 参数校验
- **Kaptcha** - 验证码

## 项目结构

```
backend/
├── src/main/java/com/realestate/
│   ├── RealEstateApplication.java    # 启动类
│   ├── config/                       # 配置类
│   │   ├── DruidConfig.java          # Druid连接池配置
│   │   ├── KaptchaConfig.java        # 验证码配置
│   │   └── WebMvcConfig.java         # Web MVC配置
│   ├── controller/                   # 控制器层
│   │   ├── UserController.java       # 用户接口
│   │   ├── HouseController.java      # 房源接口
│   │   ├── FavoriteController.java   # 收藏接口
│   │   ├── AdminController.java      # 管理接口
│   │   └── CaptchaController.java    # 验证码接口
│   ├── service/                      # 服务层接口
│   │   ├── UserService.java
│   │   ├── HouseService.java
│   │   ├── FavoriteService.java
│   │   └── impl/                     # 服务层实现
│   │       ├── UserServiceImpl.java
│   │       ├── HouseServiceImpl.java
│   │       └── FavoriteServiceImpl.java
│   ├── mapper/                       # 数据访问层
│   │   ├── UserMapper.java
│   │   ├── HouseMapper.java
│   │   └── FavoriteMapper.java
│   ├── entity/                       # 实体类
│   │   ├── User.java
│   │   ├── House.java
│   │   └── Favorite.java
│   ├── dto/                          # 数据传输对象
│   │   ├── UserRegisterDTO.java
│   │   ├── UserLoginDTO.java
│   │   ├── UserUpdateDTO.java
│   │   ├── PasswordUpdateDTO.java
│   │   ├── UserStatusUpdateDTO.java
│   │   ├── HouseSaveDTO.java
│   │   ├── HouseQueryDTO.java
│   │   ├── HouseAuditDTO.java
│   │   └── FavoriteAddDTO.java
│   ├── vo/                           # 视图对象
│   │   ├── ResultVO.java             # 统一响应
│   │   ├── UserVO.java
│   │   ├── LoginVO.java
│   │   ├── HouseListVO.java
│   │   ├── HouseDetailVO.java
│   │   ├── FavoriteVO.java
│   │   ├── PageResultVO.java
│   │   ├── StatisticsVO.java
│   │   └── CaptchaVO.java
│   ├── interceptor/                  # 拦截器
│   │   ├── LoginInterceptor.java     # 登录拦截
│   │   └── AdminInterceptor.java     # 管理员权限拦截
│   ├── exception/                    # 异常处理
│   │   ├── BusinessException.java    # 业务异常
│   │   └── GlobalExceptionHandler.java # 全局异常处理
│   └── utils/                        # 工具类
│       ├── UserContext.java          # 用户上下文
│       └── CaptchaUtil.java          # 验证码工具
├── src/main/resources/
│   ├── application.yml               # 应用配置
│   └── mapper/                       # MyBatis XML
│       ├── UserMapper.xml
│       ├── HouseMapper.xml
│       └── FavoriteMapper.xml
└── pom.xml                           # Maven配置
```

## 运行步骤

### 1. 创建数据库
```sql
CREATE DATABASE real_estate_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 修改数据库配置
编辑 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/real_estate_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 你的密码
```

### 3. 编译运行
```bash
# 编译
mvn clean compile

# 运行
mvn spring-boot:run
```

### 4. 访问API
- 基础地址：http://localhost:8080/api
- Druid监控：http://localhost:8080/druid (admin/admin)

## 默认账号

### 管理员
- 用户名：admin
- 密码：admin123

### 普通用户
- 用户名：user
- 密码：user123

## API接口文档

详见项目根目录下的 `API接口文档.md`

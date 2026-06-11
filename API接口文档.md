# 房产销售管理系统 - API接口文档

## 文档信息

- **项目名称**：房产销售管理系统（Real Estate Sales Management System）
- **版本**：v1.0.0
- **创建日期**：2026-06-07
- **基础URL**：`http://localhost:8080/api`
- **数据格式**：JSON
- **字符编码**：UTF-8

---

## 目录

1. [接口设计规范](#1-接口设计规范)
2. [统一响应格式](#2-统一响应格式)
3. [用户模块接口](#3-用户模块接口)
4. [房源模块接口](#4-房源模块接口)
5. [收藏模块接口](#5-收藏模块接口)
6. [管理模块接口](#6-管理模块接口)
7. [DTO设计](#7-dto设计)
8. [VO设计](#8-vo设计)

---

## 1. 接口设计规范

### HTTP状态码

| 状态码 | 说明 |
|--------|------|
| 200 | 请求成功 |
| 400 | 请求参数错误 |
| 401 | 未登录 |
| 403 | 无权限 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

### 权限标识

| 标识 | 说明 |
|------|------|
| 无 | 公开接口，无需登录 |
| 需要登录 | 普通用户或管理员登录后可访问 |
| 需要管理员权限 | 仅管理员角色可访问 |

---

## 2. 统一响应格式

### 成功响应

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

### 失败响应

```json
{
  "code": 500,
  "message": "错误信息",
  "data": null
}
```

### 未登录响应

```json
{
  "code": 401,
  "message": "请先登录",
  "data": null
}
```

### 无权限响应

```json
{
  "code": 403,
  "message": "无权限访问",
  "data": null
}
```

---

## 3. 用户模块接口

### 3.1 用户注册

| 项目 | 内容 |
|------|------|
| **接口名称** | 用户注册 |
| **接口说明** | 新用户注册账号 |
| **请求路径** | `POST /api/user/register` |
| **请求方式** | POST |
| **权限要求** | 无 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| username | String | 是 | 用户名，4-20位字母数字下划线 |
| password | String | 是 | 密码，6-20位 |
| confirmPassword | String | 是 | 确认密码 |
| phone | String | 是 | 手机号 |
| captcha | String | 是 | 验证码 |
| captchaKey | String | 是 | 验证码标识 |

#### 请求示例

```json
{
  "username": "zhangsan",
  "password": "123456",
  "confirmPassword": "123456",
  "phone": "13800138000",
  "captcha": "a3f7",
  "captchaKey": "uuid-string"
}
```

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户ID |
| username | String | 用户名 |
| nickname | String | 昵称 |
| createTime | String | 创建时间 |

#### 响应示例

```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "id": 10001,
    "username": "zhangsan",
    "nickname": null,
    "createTime": "2026-06-07 10:30:00"
  }
}
```

---

### 3.2 用户登录

| 项目 | 内容 |
|------|------|
| **接口名称** | 用户登录 |
| **接口说明** | 用户登录系统，创建Session |
| **请求路径** | `POST /api/user/login` |
| **请求方式** | POST |
| **权限要求** | 无 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |
| captcha | String | 是 | 验证码 |
| captchaKey | String | 是 | 验证码标识 |

#### 请求示例

```json
{
  "username": "zhangsan",
  "password": "123456",
  "captcha": "a3f7",
  "captchaKey": "uuid-string"
}
```

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户ID |
| username | String | 用户名 |
| nickname | String | 昵称 |
| avatar | String | 头像URL |
| role | Integer | 角色：0-普通用户，1-管理员 |

#### 响应示例

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "id": 10001,
    "username": "zhangsan",
    "nickname": "张三",
    "avatar": "http://xxx.com/avatar.jpg",
    "role": 0
  }
}
```

---

### 3.3 用户退出

| 项目 | 内容 |
|------|------|
| **接口名称** | 用户退出 |
| **接口说明** | 退出登录，清除Session |
| **请求路径** | `POST /api/user/logout` |
| **请求方式** | POST |
| **权限要求** | 需要登录 |

#### 请求参数

无

#### 响应示例

```json
{
  "code": 200,
  "message": "退出成功",
  "data": null
}
```

---

### 3.4 获取当前用户信息

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取当前用户信息 |
| **接口说明** | 获取当前登录用户的详细信息 |
| **请求路径** | `GET /api/user/info` |
| **请求方式** | GET |
| **权限要求** | 需要登录 |

#### 请求参数

无

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户ID |
| username | String | 用户名 |
| nickname | String | 昵称 |
| phone | String | 手机号 |
| email | String | 邮箱 |
| avatar | String | 头像URL |
| role | Integer | 角色 |
| status | Integer | 状态 |
| createTime | String | 创建时间 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 10001,
    "username": "zhangsan",
    "nickname": "张三",
    "phone": "13800138000",
    "email": "zhangsan@example.com",
    "avatar": "http://xxx.com/avatar.jpg",
    "role": 0,
    "status": 1,
    "createTime": "2026-06-07 10:30:00"
  }
}
```

---

### 3.5 修改用户信息

| 项目 | 内容 |
|------|------|
| **接口名称** | 修改用户信息 |
| **接口说明** | 修改当前用户的个人资料 |
| **请求路径** | `PUT /api/user/update` |
| **请求方式** | PUT |
| **权限要求** | 需要登录 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| nickname | String | 否 | 昵称 |
| phone | String | 否 | 手机号 |
| email | String | 否 | 邮箱 |
| avatar | String | 否 | 头像URL |

#### 请求示例

```json
{
  "nickname": "张三",
  "phone": "13800138000",
  "email": "zhangsan@example.com",
  "avatar": "http://xxx.com/avatar.jpg"
}
```

#### 响应示例

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 3.6 修改密码

| 项目 | 内容 |
|------|------|
| **接口名称** | 修改密码 |
| **接口说明** | 修改当前用户密码 |
| **请求路径** | `PUT /api/user/password` |
| **请求方式** | PUT |
| **权限要求** | 需要登录 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| oldPassword | String | 是 | 原密码 |
| newPassword | String | 是 | 新密码 |
| confirmPassword | String | 是 | 确认新密码 |

#### 请求示例

```json
{
  "oldPassword": "123456",
  "newPassword": "654321",
  "confirmPassword": "654321"
}
```

#### 响应示例

```json
{
  "code": 200,
  "message": "密码修改成功",
  "data": null
}
```

---

## 4. 房源模块接口

### 4.1 获取房源列表

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取房源列表 |
| **接口说明** | 分页获取已上架且审核通过的房源列表 |
| **请求路径** | `GET /api/house/list` |
| **请求方式** | GET |
| **权限要求** | 无 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| region | String | 否 | 区域筛选 |
| houseType | String | 否 | 房型筛选 |
| minPrice | BigDecimal | 否 | 最低总价 |
| maxPrice | BigDecimal | 否 | 最高总价 |
| minArea | BigDecimal | 否 | 最小面积 |
| maxArea | BigDecimal | 否 | 最大面积 |

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| list | Array | 房源列表 |
| total | Long | 总记录数 |
| page | Integer | 当前页码 |
| size | Integer | 每页数量 |
| pages | Integer | 总页数 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "title": "朝阳区精装修三居室",
        "community": "朝阳小区",
        "region": "朝阳区",
        "houseType": "三室两厅",
        "area": 120.50,
        "totalPrice": 580.00,
        "unitPrice": 48132.00,
        "coverImage": "http://xxx.com/house1.jpg",
        "orientation": "南北通透"
      }
    ],
    "total": 100,
    "page": 1,
    "size": 10,
    "pages": 10
  }
}
```

---

### 4.2 获取房源详情

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取房源详情 |
| **接口说明** | 获取指定房源的详细信息 |
| **请求路径** | `GET /api/house/detail/{id}` |
| **请求方式** | GET |
| **权限要求** | 无 |

#### 路径参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 房源ID |

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 房源ID |
| title | String | 标题 |
| community | String | 小区名称 |
| region | String | 区域 |
| address | String | 详细地址 |
| houseType | String | 房型 |
| area | BigDecimal | 面积 |
| totalPrice | BigDecimal | 总价 |
| unitPrice | BigDecimal | 单价 |
| floor | Integer | 楼层 |
| totalFloor | Integer | 总楼层 |
| orientation | String | 朝向 |
| decoration | String | 装修情况 |
| description | String | 描述 |
| coverImage | String | 封面图 |
| status | Integer | 状态 |
| createTime | String | 创建时间 |
| isFavorited | Boolean | 当前用户是否已收藏（登录时） |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "朝阳区精装修三居室",
    "community": "朝阳小区",
    "region": "朝阳区",
    "address": "北京市朝阳区xxx路xxx号",
    "houseType": "三室两厅",
    "area": 120.50,
    "totalPrice": 580.00,
    "unitPrice": 48132.00,
    "floor": 8,
    "totalFloor": 20,
    "orientation": "南北通透",
    "decoration": "精装修",
    "description": "房源描述...",
    "coverImage": "http://xxx.com/house1.jpg",
    "status": 1,
    "createTime": "2026-06-01 10:00:00",
    "isFavorited": false
  }
}
```

---

### 4.3 搜索房源

| 项目 | 内容 |
|------|------|
| **接口名称** | 搜索房源 |
| **接口说明** | 根据关键词搜索房源 |
| **请求路径** | `GET /api/house/search` |
| **请求方式** | GET |
| **权限要求** | 无 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| keyword | String | 是 | 搜索关键词（标题、小区、地址） |
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |

#### 响应参数

同 4.1 获取房源列表

---

## 5. 收藏模块接口

### 5.1 添加收藏

| 项目 | 内容 |
|------|------|
| **接口名称** | 添加收藏 |
| **接口说明** | 收藏指定房源 |
| **请求路径** | `POST /api/favorite/add` |
| **请求方式** | POST |
| **权限要求** | 需要登录 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| houseId | Long | 是 | 房源ID |

#### 请求示例

```json
{
  "houseId": 1
}
```

#### 响应示例

```json
{
  "code": 200,
  "message": "收藏成功",
  "data": null
}
```

---

### 5.2 取消收藏

| 项目 | 内容 |
|------|------|
| **接口名称** | 取消收藏 |
| **接口说明** | 取消收藏指定房源 |
| **请求路径** | `DELETE /api/favorite/remove/{houseId}` |
| **请求方式** | DELETE |
| **权限要求** | 需要登录 |

#### 路径参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| houseId | Long | 房源ID |

#### 响应示例

```json
{
  "code": 200,
  "message": "取消收藏成功",
  "data": null
}
```

---

### 5.3 获取收藏列表

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取收藏列表 |
| **接口说明** | 获取当前用户的收藏列表 |
| **请求路径** | `GET /api/favorite/list` |
| **请求方式** | GET |
| **权限要求** | 需要登录 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| list | Array | 收藏列表（包含房源信息） |
| total | Long | 总记录数 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 1,
        "houseId": 1,
        "title": "朝阳区精装修三居室",
        "community": "朝阳小区",
        "region": "朝阳区",
        "houseType": "三室两厅",
        "area": 120.50,
        "totalPrice": 580.00,
        "coverImage": "http://xxx.com/house1.jpg",
        "createTime": "2026-06-07 10:30:00"
      }
    ],
    "total": 5
  }
}
```

---

## 6. 管理模块接口

### 6.1 获取用户列表（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取用户列表 |
| **接口说明** | 分页获取所有用户列表 |
| **请求路径** | `GET /api/admin/users` |
| **请求方式** | GET |
| **权限要求** | 需要管理员权限 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| username | String | 否 | 用户名模糊查询 |
| role | Integer | 否 | 角色筛选 |
| status | Integer | 否 | 状态筛选 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "id": 10001,
        "username": "zhangsan",
        "nickname": "张三",
        "phone": "13800138000",
        "role": 0,
        "status": 1,
        "createTime": "2026-06-07 10:30:00"
      }
    ],
    "total": 50
  }
}
```

---

### 6.2 获取用户详情（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取用户详情 |
| **接口说明** | 获取指定用户的详细信息 |
| **请求路径** | `GET /api/admin/user/{id}` |
| **请求方式** | GET |
| **权限要求** | 需要管理员权限 |

#### 路径参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户ID |

---

### 6.3 修改用户状态（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 修改用户状态 |
| **接口说明** | 禁用或启用用户账号 |
| **请求路径** | `PUT /api/admin/user/status` |
| **请求方式** | PUT |
| **权限要求** | 需要管理员权限 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| userId | Long | 是 | 用户ID |
| status | Integer | 是 | 状态：0-禁用，1-启用 |

---

### 6.4 删除用户（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 删除用户 |
| **接口说明** | 删除指定用户 |
| **请求路径** | `DELETE /api/admin/user/{id}` |
| **请求方式** | DELETE |
| **权限要求** | 需要管理员权限 |

#### 路径参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户ID |

---

### 6.5 新增房源（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 新增房源 |
| **接口说明** | 管理员发布新房源 |
| **请求路径** | `POST /api/house` |
| **请求方式** | POST |
| **权限要求** | 需要管理员权限 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| title | String | 是 | 房源标题 |
| community | String | 否 | 小区名称 |
| region | String | 否 | 区域/商圈 |
| address | String | 否 | 详细地址 |
| houseType | String | 否 | 房型 |
| area | BigDecimal | 否 | 建筑面积 |
| totalPrice | BigDecimal | 否 | 总价 |
| floor | Integer | 否 | 所在楼层 |
| totalFloor | Integer | 否 | 总楼层 |
| orientation | String | 否 | 朝向 |
| decoration | String | 否 | 装修情况 |
| description | String | 否 | 房源描述 |
| coverImage | String | 否 | 封面图片URL |
| status | Integer | 否 | 状态 |

---

### 6.6 编辑房源（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 编辑房源 |
| **接口说明** | 修改房源信息 |
| **请求路径** | `PUT /api/house` |
| **请求方式** | PUT |
| **权限要求** | 需要管理员权限 |

#### 请求参数

同 6.5 新增房源，需额外包含 `id` 字段

---

### 6.7 删除房源（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 删除房源 |
| **接口说明** | 删除指定房源 |
| **请求路径** | `DELETE /api/house/{id}` |
| **请求方式** | DELETE |
| **权限要求** | 需要管理员权限 |

#### 路径参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 房源ID |

---

### 6.8 获取所有房源（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取所有房源 |
| **接口说明** | 获取所有房源（包含待审核、已下架） |
| **请求路径** | `GET /api/admin/houses` |
| **请求方式** | GET |
| **权限要求** | 需要管理员权限 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| status | Integer | 否 | 状态筛选 |
| auditStatus | Integer | 否 | 审核状态筛选 |
| title | String | 否 | 标题模糊查询 |

---

### 6.9 审核房源（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 审核房源 |
| **接口说明** | 审核通过或驳回房源 |
| **请求路径** | `PUT /api/admin/house/audit` |
| **请求方式** | PUT |
| **权限要求** | 需要管理员权限 |

#### 请求参数

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|---------|------|
| houseId | Long | 是 | 房源ID |
| auditStatus | Integer | 是 | 审核状态：1-通过，2-驳回 |
| rejectReason | String | 否 | 驳回原因 |

---

### 6.10 获取统计数据（管理员）

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取统计数据 |
| **接口说明** | 获取系统统计数据 |
| **请求路径** | `GET /api/admin/statistics` |
| **请求方式** | GET |
| **权限要求** | 需要管理员权限 |

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| totalUsers | Long | 总用户数 |
| totalHouses | Long | 总房源数 |
| totalFavorites | Long | 总收藏数 |
| todayNewUsers | Long | 今日新增用户 |
| todayNewHouses | Long | 今日新增房源 |
| pendingAuditHouses | Long | 待审核房源数 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalUsers": 1000,
    "totalHouses": 500,
    "totalFavorites": 2000,
    "todayNewUsers": 10,
    "todayNewHouses": 5,
    "pendingAuditHouses": 20
  }
}
```

---

### 6.11 获取验证码

| 项目 | 内容 |
|------|------|
| **接口名称** | 获取验证码 |
| **接口说明** | 获取图形验证码 |
| **请求路径** | `GET /api/captcha` |
| **请求方式** | GET |
| **权限要求** | 无 |

#### 响应参数

| 参数名 | 类型 | 说明 |
|--------|------|------|
| captchaKey | String | 验证码标识 |
| captchaImage | String | Base64编码的图片 |

#### 响应示例

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "captchaKey": "550e8400-e29b-41d4-a716-446655440000",
    "captchaImage": "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAA..."
  }
}
```

---

## 7. DTO设计

### 7.1 用户模块DTO

```java
// 用户注册请求DTO
public class UserRegisterDTO {
    @NotBlank(message = "用户名不能为空")
    @Pattern(regexp = "^[a-zA-Z0-9_]{4,20}$", message = "用户名必须为4-20位字母数字下划线")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度为6-20位")
    private String password;

    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;

    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @NotBlank(message = "验证码不能为空")
    private String captcha;

    @NotBlank(message = "验证码标识不能为空")
    private String captchaKey;
}

// 用户登录请求DTO
public class UserLoginDTO {
    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    @NotBlank(message = "验证码不能为空")
    private String captcha;

    @NotBlank(message = "验证码标识不能为空")
    private String captchaKey;
}

// 用户信息更新DTO
public class UserUpdateDTO {
    @Size(max = 50, message = "昵称长度不能超过50")
    private String nickname;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Email(message = "邮箱格式不正确")
    @Size(max = 100, message = "邮箱长度不能超过100")
    private String email;

    @Size(max = 500, message = "头像URL长度不能超过500")
    private String avatar;
}

// 修改密码DTO
public class PasswordUpdateDTO {
    @NotBlank(message = "原密码不能为空")
    private String oldPassword;

    @NotBlank(message = "新密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度为6-20位")
    private String newPassword;

    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;
}

// 用户状态更新DTO（管理员）
public class UserStatusUpdateDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "状态不能为空")
    @Min(value = 0, message = "状态值不正确")
    @Max(value = 1, message = "状态值不正确")
    private Integer status;
}
```

### 7.2 房源模块DTO

```java
// 房源查询条件DTO
public class HouseQueryDTO {
    private Integer page = 1;
    private Integer size = 10;
    private String region;
    private String houseType;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private BigDecimal minArea;
    private BigDecimal maxArea;
    private String keyword;
    private Integer status;
    private Integer auditStatus;
}

// 房源创建/更新DTO
public class HouseSaveDTO {
    private Long id;  // 更新时传入

    @NotBlank(message = "房源标题不能为空")
    @Size(max = 200, message = "标题长度不能超过200")
    private String title;

    @Size(max = 100, message = "小区名称长度不能超过100")
    private String community;

    @Size(max = 50, message = "区域长度不能超过50")
    private String region;

    @Size(max = 200, message = "地址长度不能超过200")
    private String address;

    @Size(max = 20, message = "房型长度不能超过20")
    private String houseType;

    @DecimalMin(value = "0", message = "面积必须大于0")
    private BigDecimal area;

    @DecimalMin(value = "0", message = "总价必须大于0")
    private BigDecimal totalPrice;

    private Integer floor;
    private Integer totalFloor;

    @Size(max = 20, message = "朝向长度不能超过20")
    private String orientation;

    @Size(max = 20, message = "装修情况长度不能超过20")
    private String decoration;

    private String description;

    @Size(max = 500, message = "图片URL长度不能超过500")
    private String coverImage;

    private Integer status;
}

// 房源审核DTO
public class HouseAuditDTO {
    @NotNull(message = "房源ID不能为空")
    private Long houseId;

    @NotNull(message = "审核状态不能为空")
    @Min(value = 1, message = "审核状态值不正确")
    @Max(value = 2, message = "审核状态值不正确")
    private Integer auditStatus;

    private String rejectReason;
}
```

### 7.3 收藏模块DTO

```java
// 添加收藏DTO
public class FavoriteAddDTO {
    @NotNull(message = "房源ID不能为空")
    private Long houseId;
}
```

---

## 8. VO设计

### 8.1 用户模块VO

```java
// 用户基础信息VO
public class UserVO {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private Integer role;
}

// 用户详情VO
public class UserDetailVO {
    private Long id;
    private String username;
    private String nickname;
    private String phone;
    private String email;
    private String avatar;
    private Integer role;
    private Integer status;
    private LocalDateTime createTime;
}

// 登录响应VO
public class LoginVO {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private Integer role;
}
```

### 8.2 房源模块VO

```java
// 房源列表项VO
public class HouseListVO {
    private Long id;
    private String title;
    private String community;
    private String region;
    private String houseType;
    private BigDecimal area;
    private BigDecimal totalPrice;
    private BigDecimal unitPrice;
    private String coverImage;
    private String orientation;
}

// 房源详情VO
public class HouseDetailVO {
    private Long id;
    private String title;
    private String community;
    private String region;
    private String address;
    private String houseType;
    private BigDecimal area;
    private BigDecimal totalPrice;
    private BigDecimal unitPrice;
    private Integer floor;
    private Integer totalFloor;
    private String orientation;
    private String decoration;
    private String description;
    private String coverImage;
    private Integer status;
    private Integer auditStatus;
    private LocalDateTime createTime;
    private Boolean isFavorited;
}

// 房源管理列表VO（管理员）
public class HouseAdminVO {
    private Long id;
    private String title;
    private String community;
    private String region;
    private BigDecimal totalPrice;
    private String coverImage;
    private Integer status;
    private Integer auditStatus;
    private String creatorName;
    private LocalDateTime createTime;
}
```

### 8.3 收藏模块VO

```java
// 收藏列表项VO
public class FavoriteVO {
    private Long id;
    private Long houseId;
    private String title;
    private String community;
    private String region;
    private String houseType;
    private BigDecimal area;
    private BigDecimal totalPrice;
    private String coverImage;
    private LocalDateTime createTime;
}
```

### 8.4 通用VO

```java
// 分页结果VO
public class PageResultVO<T> {
    private List<T> list;
    private Long total;
    private Integer page;
    private Integer size;
    private Integer pages;
}

// 统计信息VO
public class StatisticsVO {
    private Long totalUsers;
    private Long totalHouses;
    private Long totalFavorites;
    private Long todayNewUsers;
    private Long todayNewHouses;
    private Long pendingAuditHouses;
}

// 验证码VO
public class CaptchaVO {
    private String captchaKey;
    private String captchaImage;
}

// 统一响应VO
public class ResultVO<T> {
    private Integer code;
    private String message;
    private T data;
}
```

---

## 附录：接口清单

| 序号 | 接口名称 | 请求路径 | 请求方式 | 权限要求 |
|------|---------|---------|---------|---------|
| 1 | 用户注册 | /api/user/register | POST | 无 |
| 2 | 用户登录 | /api/user/login | POST | 无 |
| 3 | 用户退出 | /api/user/logout | POST | 需要登录 |
| 4 | 获取当前用户信息 | /api/user/info | GET | 需要登录 |
| 5 | 修改用户信息 | /api/user/update | PUT | 需要登录 |
| 6 | 修改密码 | /api/user/password | PUT | 需要登录 |
| 7 | 获取房源列表 | /api/house/list | GET | 无 |
| 8 | 获取房源详情 | /api/house/detail/{id} | GET | 无 |
| 9 | 搜索房源 | /api/house/search | GET | 无 |
| 10 | 添加收藏 | /api/favorite/add | POST | 需要登录 |
| 11 | 取消收藏 | /api/favorite/remove/{houseId} | DELETE | 需要登录 |
| 12 | 获取收藏列表 | /api/favorite/list | GET | 需要登录 |
| 13 | 获取用户列表 | /api/admin/users | GET | 需要管理员权限 |
| 14 | 获取用户详情 | /api/admin/user/{id} | GET | 需要管理员权限 |
| 15 | 修改用户状态 | /api/admin/user/status | PUT | 需要管理员权限 |
| 16 | 删除用户 | /api/admin/user/{id} | DELETE | 需要管理员权限 |
| 17 | 新增房源 | /api/house | POST | 需要管理员权限 |
| 18 | 编辑房源 | /api/house | PUT | 需要管理员权限 |
| 19 | 删除房源 | /api/house/{id} | DELETE | 需要管理员权限 |
| 20 | 获取所有房源 | /api/admin/houses | GET | 需要管理员权限 |
| 21 | 审核房源 | /api/admin/house/audit | PUT | 需要管理员权限 |
| 22 | 获取统计数据 | /api/admin/statistics | GET | 需要管理员权限 |
| 23 | 获取验证码 | /api/captcha | GET | 无 |

---

**文档结束**

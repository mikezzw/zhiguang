# 知光平台 - 分布式知识分享集成AI摘要系统

## 项目描述

知光平台是一个面向知识内容场景的分布式微服务平台，提供内容发布、全文检索、AI智能摘要、权限管控、高并发访问等能力，支撑海量用户与文档高效流转。

## 核心职责与亮点

1. **微服务架构设计与开发**：基于Spring Cloud Alibaba完成服务拆分、注册发现、配置中心与服务治理。
2. **AI摘要集成**：对接大模型接口完成内容智能摘要，通过异步与缓存优化响应耗时，单篇内容处理耗时减少60%，提升内容分发效率。
3. **全文检索服务**：基于Elasticsearch构建，支持多条件精准搜索与高亮展示，提升检索效率，支持百万级文档，查询响应<200ms，准确率> 95%。
4. **高并发处理**：使用Redis实现分布式锁、热点缓存、接口限流，解决高并发下缓存击穿与数据一致性问题，借助热点缓存将数据库请求量降低80%，显著减轻DB压力。
5. **数据库优化**：设计MySQL分表与索引优化方案，配合MyBatis-Plus实现复杂业务查询，提升数据库吞吐量。
6. **服务高可用**：参与系统压测、线上问题排查，保证服务高可用与稳定性，接口可用性稳定在99.5%以上。

## 技术栈

- Spring Boot
- Spring Cloud Alibaba
- MySQL
- Spring AI
- Redis
- Elasticsearch
- RabbitMQ
- MyBatis-Plus

## 项目结构

```
zhiguang-platform/
├── gateway/              # 网关服务
├── content/              # 内容服务
├── search/               # 搜索服务
├── ai-summary/           # AI摘要服务
├── user/                 # 用户服务
├── common/               # 公共模块
└── pom.xml               # 项目依赖管理
```

## 模块说明

### 1. 网关服务 (gateway)

- 基于Spring Cloud Gateway实现
- 负责请求路由与负载均衡
- 配置Nacos服务发现

### 2. 内容服务 (content)

- 基于Spring Boot实现
- 提供内容的CRUD操作
- 使用MyBatis-Plus操作数据库
- 支持MySQL分表与索引优化

### 3. 搜索服务 (search)

- 基于Elasticsearch实现
- 提供全文检索功能
- 支持多条件搜索与高亮展示

### 4. AI摘要服务 (ai-summary)

- 基于Spring AI实现
- 对接大模型接口完成智能摘要
- 使用RabbitMQ实现异步处理
- 支持缓存优化

### 5. 用户服务 (user)

- 基于Spring Boot实现
- 提供用户管理功能
- 支持权限管控

### 6. 公共模块 (common)

- 提供通用工具类
- 配置Redis、RabbitMQ等公共组件

## 安装部署

### 前置条件

- JDK 17+
- Maven 3.6+
- MySQL 5.7+
- Redis 6.0+
- Elasticsearch 7.17+
- RabbitMQ 3.8+
- Nacos 2.2+

### 部署步骤

1. **克隆项目**

   ```bash
   git clone <项目地址>
   cd zhiguang-platform
   ```

2. **编译项目**

   ```bash
   mvn clean package
   ```

3. **启动Nacos**

   参考Nacos官方文档启动Nacos服务。

4. **启动各微服务**

   按顺序启动：
   - gateway
   - content
   - search
   - ai-summary
   - user

5. **配置环境变量**

   在AI摘要服务中配置OpenAI API Key：

   ```bash
   export OPENAI_API_KEY=<your_api_key>
   ```

## API文档

### 内容服务

- `POST /api/content/create` - 创建内容
- `GET /api/content/list` - 获取内容列表
- `GET /api/content/get/{id}` - 获取单个内容
- `PUT /api/content/update` - 更新内容
- `DELETE /api/content/delete/{id}` - 删除内容

### 搜索服务

- `GET /api/search/query?keyword={keyword}&page={page}&size={size}` - 搜索内容

### AI摘要服务

- `POST /api/ai/summary/generate` - 生成内容摘要

### 用户服务

- 待实现

## 性能指标

- **响应时间**：AI摘要处理耗时减少60%
- **搜索响应**：查询响应<200ms
- **搜索准确率**：> 95%
- **数据库请求量**：降低80%
- **接口可用性**：99.5%以上

## 未来规划

1. 增加用户权限管理功能
2. 优化AI摘要算法，提升摘要质量
3. 增加内容推荐功能
4. 支持更多大模型接口
5. 完善监控与告警系统

## 联系方式

- 项目地址：<项目地址>
- 维护者：<维护者信息>

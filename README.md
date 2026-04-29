# 企业员工与职务管理系统

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-brightgreen?style=flat-square&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.6+-red?style=flat-square&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

**基于 Spring Boot 的企业级员工信息管理平台**

[功能特性](#-功能特性) • [技术栈](#-技术栈) • [快速开始](#-快速开始) • [项目结构](#-项目结构) • [作者](#-作者)

</div>

---

## 📋 项目简介

这是一个基于 **Spring Boot** 框架开发的企业员工与职务管理系统，于学校实训期间完成，实现了完整的员工信息管理、职务管理、用户认证等功能。项目采用前后端分离架构，提供 RESTful API 接口。

### ✨ 核心功能

- 🔐 **用户认证系统**：安全的登录验证机制
- 👥 **员工管理**：员工的增删改查（CRUD）操作
- 💼 **职务管理**：职务信息的完整管理
- 📊 **数据可视化**：数据统计与分析页面
- 🎨 **友好界面**：简洁美观的前端交互界面
- ⚠️ **统一异常处理**：完善的错误处理机制
- 📦 **统一结果封装**：标准化的 API 响应格式

---

## 🛠️ 技术栈

### 后端技术
- **核心框架**：Spring Boot 4.0.1
- **Web 框架**：Spring MVC
- **持久层**：
  - MyBatis 4.0.1
  - Spring Data JPA
- **数据库**：MySQL 8.0+
- **连接池**：Druid 1.2.20
- **工具库**：Lombok

### 前端技术
- **基础**：HTML5 + CSS3 + JavaScript
- **库**：jQuery
- **架构**：前后端分离

### 开发工具
- **构建工具**：Maven 3.6+
- **JDK 版本**：Java 17
- **IDE**：IntelliJ IDEA / Eclipse

---

## 🚀 快速开始

### 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本
- MySQL 8.0 或更高版本
- IDE（推荐 IntelliJ IDEA）

### 安装步骤

#### 1. 克隆项目

```bash
git clone https://github.com/hzy-sunstone/employee-management-system.git
cd employee-management-system
```

#### 2. 配置数据库

在 MySQL 中创建数据库，并修改 `src/main/resources/application.yml` 配置文件：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/your_database_name?useSSL=false&serverTimezone=UTC
    username: your_username
    password: your_password
```

#### 3. 创建数据表

根据项目中的实体类创建对应的数据库表：
- `emp` 表：员工信息
- `duty` 表：职务信息
- `login` 表：登录用户信息

#### 4. 编译运行

```bash
# 方式一：使用 Maven 运行
mvn spring-boot:run

# 方式二：打包后运行
mvn clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

#### 5. 访问应用

浏览器访问：`http://localhost:8080`

默认登录页面：`http://localhost:8080/pages/login.html`

---

## 📁 项目结构

```
employee-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/zretc/
│   │   │   ├── controller/          # 控制层
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── PrimaryController.java
│   │   │   │   └── ProjectExceptionAdvice.java
│   │   │   ├── service/             # 业务逻辑层
│   │   │   │   ├── impl/
│   │   │   │   │   ├── LoginServiceImpl.java
│   │   │   │   │   ├── EmpServiceImpl.java
│   │   │   │   │   └── DutyServiceImpl.java
│   │   │   │   ├── LoginService.java
│   │   │   │   ├── EmpService.java
│   │   │   │   └── DutyService.java
│   │   │   ├── dao/                 # 数据访问层
│   │   │   │   ├── LoginReposity.java
│   │   │   │   ├── EmpRepository.java
│   │   │   │   └── DutyRepository.java
│   │   │   ├── pojo/                # 实体类
│   │   │   │   ├── Password.java
│   │   │   │   ├── Emp.java
│   │   │   │   └── Duty.java
│   │   │   ├── util/                # 工具类
│   │   │   │   ├── Result.java
│   │   │   │   ├── Code.java
│   │   │   │   ├── BusinessException.java
│   │   │   │   └── SystemException.java
│   │   │   └── DemoApplication.java # 启动类
│   │   └── resources/
│   │       ├── static/              # 静态资源
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── pages/           # HTML 页面
│   │       └── application.yml      # 配置文件
│   └── test/                        # 测试代码
├── pom.xml                          # Maven 配置
├── README.md                        # 项目说明
├── .gitignore                       # Git 忽略配置
└── LICENSE                          # 开源协议
```

---

## 🎯 设计亮点

### 1. 分层架构设计
采用经典的 **MVC 三层架构**，职责清晰：
- **Controller 层**：处理 HTTP 请求，参数校验
- **Service 层**：业务逻辑处理，事务控制
- **DAO 层**：数据持久化操作

### 2. 统一异常处理
使用 `@ControllerAdvice` 实现全局异常捕获：
```java
@ControllerAdvice
public class ProjectExceptionAdvice {
    // 统一处理业务异常和系统异常
}
```

### 3. 标准化响应格式
所有 API 返回统一的 `Result` 对象：
```json
{
  "code": 200,
  "msg": "success",
  "data": {}
}
```

### 4. Druid 连接池优化
集成阿里巴巴 Druid 数据源，提供：
- 高效的数据库连接管理
- SQL 监控与性能分析
- 防止 SQL 注入

### 5. Lombok 简化代码
使用 Lombok 注解减少样板代码，提高开发效率：
- `@Data`：自动生成 getter/setter
- `@AllArgsConstructor` / `@NoArgsConstructor`：构造方法

---

## 🔧 常见问题

### Q1: 启动时数据库连接失败？
**A:** 请检查：
1. MySQL 服务是否已启动
2. `application.yml` 中的数据库配置是否正确
3. 数据库用户名密码是否正确
4. 数据库是否已创建

### Q2: Maven 依赖下载失败？
**A:** 尝试以下方法：
```bash
# 清理缓存重新下载
mvn clean install -U

# 或配置国内镜像（阿里云）
```

### Q3: 端口被占用？
**A:** 修改 `application.yml` 中的端口配置：
```yaml
server:
  port: 8081  # 修改为其他可用端口
```

---

## 📝 更新日志

### v1.0.0 (2024-01-XX)
- ✅ 完成用户登录认证功能
- ✅ 实现员工管理 CRUD 操作
- ✅ 实现职务管理 CRUD 操作
- ✅ 集成 Druid 数据源
- ✅ 统一异常处理机制
- ✅ RESTful API 设计

---

## 👤 作者

**何郑亚**

- 📧 邮箱：[3377431845@qq.com](mailto:3377431845@qq.com)
- 💻 GitHub：[@hzy-sunstone](https://github.com/hzy-sunstone)
- 🌐 项目地址：[employee-management-system](https://github.com/hzy-sunstone/employee-management-system)

---

## 📄 开源协议

本项目采用 [MIT](LICENSE) 开源协议，详情请查看 [LICENSE](LICENSE) 文件。

---

## 🙏 致谢

感谢以下开源项目和技术：
- [Spring Boot](https://spring.io/projects/spring-boot)
- [MyBatis](https://mybatis.org/mybatis-3/)
- [MySQL](https://www.mysql.com/)
- [Druid](https://github.com/alibaba/druid)
- [Lombok](https://projectlombok.org/)

---

<div align="center">

**如果这个项目对你有帮助，欢迎 ⭐ Star 支持一下！**

Made with ❤️ by 何郑亚

</div>

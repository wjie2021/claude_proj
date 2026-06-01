# Claude 项目集

一个用于练习和学习的多项目集合，包含多个前后端项目。

## 项目结构

```text
claude_proj/
│
├── sqlfmatter/                # SQL格式化工具项目
│   ├── frontend/              # React + antd 前端
│   │   ├── public/
│   │   ├── src/
│   │   │   ├── components/
│   │   │   │   └── SqlFormatter.js
│   │   │   ├── App.js
│   │   │   ├── App.css
│   │   │   └── index.js
│   │   └── package.json
│   │
│   └── backend/               # Spring Boot 后端
│       ├── src/main/java/com/sql/formatter/
│       │   ├── SqlFormatterApplication.java
│       │   ├── controller/
│       │   │   └── SqlFormatController.java
│       │   └── service/
│       │       └── SqlFormatService.java
│       ├── src/main/resources/
│       │   └── application.yml
│       └── pom.xml
│
└── README.md                  # 本文件
```

---

## SQL格式化工具

一个基于 React + Spring Boot 的 SQL 格式化工具，支持将未格式化的 SQL 语句格式化为易读的形式。

## 功能特性

- **字段换行**：查询字段每行显示 5 个
- **关键字右对齐**：SELECT、FROM、WHERE 等关键字右对齐显示
- **智能识别**：自动识别 JOIN、GROUP BY、ORDER BY 等子句
- **一键复制**：格式化后可一键复制到剪贴板
- **示例SQL**：内置示例 SQL，方便体验

## 快速开始

### 后端启动

1. 确保已安装 JDK 1.8 和 Maven
2. 进入后端目录并启动：

```bash
cd sqlfmatter/backend
mvn spring-boot:run
```

后端将在 <http://localhost:8080> 启动

### 前端启动

1. 确保已安装 Node.js
2. 进入前端目录并启动：

```bash
cd sqlfmatter/frontend
npm install
npm start
```

前端将在 <http://localhost:3000> 启动

## 格式化规则

### 输入示例

```sql
SELECT id, username, email, phone, address, city, state, zip_code, country, created_at, updated_at, status, role, department FROM users WHERE status = 'active' AND role = 'admin' ORDER BY created_at DESC LIMIT 100
```

### 输出示例

```sql
  SELECT id, username, email, phone, address,
         city, state, zip_code, country, created_at,
         updated_at, status, role, department
    FROM users
   WHERE status = 'active'
     AND role = 'admin'
ORDER BY created_at DESC
   LIMIT 100
```

## 技术栈

### 前端

- React 18
- Ant Design 5
- Axios

### 后端

- Spring Boot 2.7
- JDK 1.8
- Maven

## API 接口

### 格式化SQL

**POST** `/api/sql/format`

请求体：

```json
{
  "sql": "SELECT * FROM users WHERE id = 1"
}
```

响应：

```json
{
  "success": true,
  "data": "SELECT * FROM users WHERE id = 1"
}
```

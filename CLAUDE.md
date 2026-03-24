# 项目愿景

一个基于 Spring Boot 的文档处理服务，核心功能为使用 Apache POI 库解析和处理 Word 文档（.doc/.docx）。

---

## 架构总览

```mermaid
graph TD
    A["(根) doc"] --> B["src/main/java/com/example/doc"];
    A --> C["src/main/resources"];
    A --> D["src/test/java/com/example/doc"];

    click B "./src/main/java/com/example/doc/CLAUDE.md" "查看主模块文档"
```

---

## 模块索引

| 模块路径 | 职责 | 入口文件 | 测试 | 关键依赖 |
|----------|------|----------|------|----------|
| `src/main/java/com/example/doc/` | 主应用模块 - 文档处理核心 | DocApplication.java | DocApplicationTests.java | spring-boot-starter, apache-poi |

---

## 运行与开发

### 环境要求
- Java 17
- Maven 3.6+

### 构建命令
```bash
./mvnw clean package    # 构建
./mvnw spring-boot:run # 运行
./mvnw test            # 测试
```

### 端口
- 默认端口：8080（由 Spring Boot 自动配置）

---

## 测试策略

- 基础 Spring Boot 上下文测试（`@SpringBootTest`）
- 暂无业务层测试覆盖

---

## 编码规范

- Java 命名规范（驼峰式）
- 使用 Lombok 减少样板代码
- POI 用于 Word 文档解析

---

## AI 使用指引

### 代码修改注意
1. Apache POI 操作 Word 时注意资源释放
2. Spring Boot 4.0 为最新主版本，注意兼容性

### 新增功能建议
1. 添加 Controller 层暴露 REST API
2. 增加文档转换功能（doc -> pdf/html）
3. 添加文档元数据提取

---

## 变更记录 (Changelog)

| 时间 | 操作 | 说明 |
|------|------|------|
| 2026-03-24 16:06:34 | 初始化文档 | 生成 CLAUDE.md，识别项目结构 |
[根目录](../../CLAUDE.md) > **src/main/java/com/example/doc**

---

## 模块职责

主应用入口模块，负责 Spring Boot 应用启动。核心业务围绕 Apache POI 文档处理展开（目前为骨架状态）。

---

## 入口与启动

**主类**: `com.example.doc.DocApplication`
```java
@SpringBootApplication
public class DocApplication {
    public static void main(String[] args) {
        SpringApplication.run(DocApplication.class, args);
    }
}
```

---

## 对外接口

暂无 REST API（项目为骨架状态）

---

## 关键依赖与配置

| 依赖 | 版本 | 用途 |
|------|------|------|
| spring-boot-starter | 4.0.4 | 核心框架 |
| apache-poi (poi, poi-ooxml, poi-scratchpad, poi-ooxml-schemas) | 4.1.2 | Word 文档解析 |
| lombok | - | 简化代码 |

**配置**: `src/main/resources/application.properties`
```properties
spring.application.name=doc
```

---

## 数据模型

暂无数据库配置和实体类

---

## 测试与质量

**测试类**: `com.example.doc.DocApplicationTests`
- 基础上下文加载测试
- 无业务层单元测试

---

## 常见问题 (FAQ)

**Q**: 项目无法启动？
**A**: 检查 Java 版本是否为 17，端口 8080 是否被占用。

**Q**: POI 处理大文档内存溢出？
**A**: 配置 JVM `-Xmx` 参数，或使用 SXSSFWorkbook 流式处理。

---

## 相关文件清单

| 路径 | 说明 |
|------|------|
| `src/main/java/com/example/doc/DocApplication.java` | 应用入口 |
| `src/test/java/com/example/doc/DocApplicationTests.java` | 测试类 |
| `pom.xml` | Maven 配置 |
| `src/main/resources/application.properties` | 应用配置 |

---

## 变更记录 (Changelog)

| 时间 | 操作 | 说明 |
|------|------|------|
| 2026-03-24 16:06:34 | 初始化文档 | 生成模块 CLAUDE.md |
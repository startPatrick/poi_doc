# Repository Guidelines

## 项目结构与模块组织
- 本仓库采用标准 Maven + Spring Boot 目录结构。
- 根目录构建文件包括 `pom.xml`、`mvnw`、`mvnw.cmd`。
- 应用主代码位于 `src/main/java/com/example/doc`。
- 运行配置位于 `src/main/resources/application.properties`。
- 测试代码与主包路径保持镜像，位于 `src/test/java/com/example/doc`。
- 文档建议放在根目录（如 `HELP.md`、`CLAUDE.md`），避免与运行时代码混放。

## 构建、测试与本地开发命令
- `./mvnw clean compile`（Windows: `mvnw.cmd clean compile`）：编译全部源码。
- `./mvnw test`：执行单元测试与集成测试。
- `./mvnw spring-boot:run`：本地启动服务进行联调。
- `./mvnw clean verify`：执行接近 CI 的完整校验流程。
- `./mvnw package`：构建发布产物到 `target/` 目录。

## 编码风格与命名约定
- Java 代码使用 4 空格缩进，禁止 Tab。
- 包名使用全小写，例如 `com.example.doc`。
- 类名使用 `PascalCase`，方法与字段使用 `camelCase`，常量使用 `UPPER_SNAKE_CASE`。
- 按职责命名后缀，如 `Controller`、`Service`、`Repository`。
- 优先构造器注入，方法保持短小并聚焦单一职责。

## 测试规范
- 测试文件放在 `src/test/java`，并与生产代码保持一致的包路径。
- 测试类命名使用 `*Tests`（示例：`DocApplicationTests`）。
- 测试方法建议使用行为描述式命名（示例：`shouldCreateDocumentWhenInputIsValid`）。
- 每次修复缺陷必须补充或更新对应回归测试后再合并。

## 提交与 Pull Request 规范
- 现有历史偏向“简短 + 目的优先”的提交信息（如 `bug修复`、`sql优化`、`MySQL链接优化`）。
- 每个提交聚焦一个独立变更，避免混入无关修改。
- 推荐格式：`<area>: <change summary>`。
- PR 至少包含：变更说明、原因、关联任务/Issue、测试证据（至少附 `./mvnw test` 结果）。
- 涉及接口或页面行为变化时，附请求/响应样例或截图。

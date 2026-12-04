# 参与开发

## 环境

- JDK 25
- 无需全局安装 Gradle，使用仓库自带 Wrapper

## 构建与测试

```bash
./gradlew build
```

Windows 使用 `gradlew.bat build`。

## 代码约定

- 包名：核心 `com.customrpg.*`，增补插件 `com.customrpg.addon.<名称>.*`。
- 增补插件只能引用核心的 `com.customrpg.api` 包。
- 增补插件之间只能软依赖，必须处理未安装时的降级。
- 不要修改 `plugin.yml` 的 `name`、`main`、`depend`。
- 不要修改根构建脚本中的 Java、Paper、JUnit 版本。
- 主线程不做阻塞 I/O；耗时任务异步执行。

## 提交

- 一个提交只做一件事，信息用中文或英文均可。
- 提交前运行 `./gradlew build`。
- 不要提交 `build/`、`.gradle/`、日志、密钥或服务器配置。

# 更新记录

格式参考 Keep a Changelog；版本号遵循语义化版本。

## [Unreleased]

### Added

- GitHub 构建流水线、Issue / PR 模板、Dependabot 配置。
- 核心插件 `/crpg` 主命令骨架（`help`、`version`）。
- 核心 `plugin.yml` 权限节点声明。

### Changed

- README 重写为插件仓库说明。
- 所有插件补充 `authors` 与 `website` 元数据。

## [0.1.0-SNAPSHOT] - 2026-12-04

### Added

- 多工程 Gradle 骨架：1 个核心插件 + 13 个增补插件。
- 统一构建配置：Java 25、Paper API 26.3、JUnit 6.1.3。
- 核心 `plugin.yml` 打包与版本展开自检。

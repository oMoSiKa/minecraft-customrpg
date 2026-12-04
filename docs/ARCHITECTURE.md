# 架构说明

## 总览

本仓库是一个 Gradle 多工程（multi-project）构建，产出一组 Paper 插件：

- `CustomRPG-Core`：必装底座，提供属性、生命与状态、伤害管线、物品模型、结算中心、菜单框架、外部对接与审计。
- 13 个增补插件：按玩法拆分，全部硬依赖 Core，彼此之间只能软依赖。

```text
                     +----------------------+
                     |   CustomRPG-Core     |
                     |  stat / vital        |
                     |  combat / item       |
                     |  settle / gui        |
                     |  hook / audit / api  |
                     +----------+-----------+
                                |
        +-----------------------+-----------------------+
        |                       |                       |
  CustomRPG-Actions      CustomRPG-Sanity         CustomRPG-HUD
  CustomRPG-Craft        CustomRPG-Economy        CustomRPG-Redeem
  CustomRPG-Storage      CustomRPG-Trade          CustomRPG-Market
  CustomRPG-Shop         CustomRPG-Lottery        CustomRPG-Dungeon
  CustomRPG-Quest
```

## Core 包结构

| 包 | 职责 |
|---|---|
| `com.customrpg` | 插件入口 `CustomRpgCorePlugin` |
| `com.customrpg.core` | 生命周期、主命令、服务注册 |
| `com.customrpg.api` | 对外公开接口与事件（增补插件唯一可用入口） |
| `com.customrpg.stat` | 属性中枢与外部属性来源 |
| `com.customrpg.vital` | 生命、护盾、体力、蓝量、状态（Buff / Debuff）托管 |
| `com.customrpg.combat` | 分阶段伤害管线、命中判定与承伤计算 |
| `com.customrpg.item` | 物品模板、唯一 ID、Lore 与标签读取 |
| `com.customrpg.gui` | 通用箱子菜单框架 |
| `com.customrpg.settle` | 结算中心：交易、商店、兑换、奖励统一入账 |
| `com.customrpg.hook` | CraftEngine、MythicMobs、WorldGuard、PlaceholderAPI 等适配 |
| `com.customrpg.audit` | 管理员操作审计与日志写入 |

## 依赖规则

| 规则 | 说明 |
|---|---|
| 硬依赖 | 所有增补插件在 `plugin.yml` 中 `depend: [CustomRPG-Core]` |
| 软依赖 | 增补插件之间只允许 `softdepend`，且必须做“未安装”降级 |
| API 边界 | 增补插件只能引用 `com.customrpg.api`，不得引用 Core 内部包 |
| 接口演进 | 只加不删；删除前先标记废弃并保留至少一个版本 |
| 命令归属 | 所有子命令挂在 `/crpg` 下，由所属插件注册 |
| 元数据稳定 | `plugin.yml` 的 `name`、`main`、`depend` 不应修改 |

## 运行模型

- 主线程只做轻量调度与状态读取；重计算与 I/O 走异步。
- 伤害管线按阶段推进，每个阶段可被事件监听器修改或取消。
- 结算中心是金币、点券、物品与奖励的唯一入口，保证账目一致。
- 所有可选前置缺失时，对应能力关闭并记录一次警告，不影响启动。

## 构建产物

```text
core/build/libs/CustomRPG-Core-<版本>.jar
addons/actions/build/libs/CustomRPG-Actions-<版本>.jar
...（其余增补插件同理）
```

## 扩展方式

1. 新建独立插件，声明 `depend: [CustomRPG-Core]`。
2. 只依赖 `com.customrpg.api` 中的接口与事件。
3. 需要新能力时，先在 Core 的 `api` 包补接口或事件，再实现。
4. 可选前置一律按软依赖处理。

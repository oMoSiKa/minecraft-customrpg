# minecraft-customrpg · CustomRPG 插件组

面向 Paper（纸端）26.3 / Java 25 的 RPG 插件组：1 个核心插件 + 13 个可选增补插件。
核心负责属性、生命与状态、伤害管线、物品、结算、菜单、对接与审计；增补插件提供具体玩法。

> 当前状态：**工程骨架**。构建、插件描述、命令入口与权限节点已就位，玩法逻辑按任务卡 T01–T25 实现。
> 许可证（License）：待定（TBD）。

## 插件一览

| 目录 | 插件名 | 作用 | 安装 |
|---|---|---|---|
| `core/` | CustomRPG-Core | 属性、生命/状态、伤害管线、物品、结算、菜单、对接、审计 | 必装 |
| `addons/actions/` | CustomRPG-Actions | 动作与连招 | 可选 |
| `addons/sanity/` | CustomRPG-Sanity | 理智、意志检定与美德 | 可选 |
| `addons/hud/` | CustomRPG-HUD | 悬浮 HUD（抬头显示）、飘字回退、多色心形 | 可选 |
| `addons/craft/` | CustomRPG-Craft | 制作、升阶、镶嵌、分解 | 可选 |
| `addons/economy/` | CustomRPG-Economy | 转账、排行、管理员加减钱、Vault 桥接 | 可选 |
| `addons/redeem/` | CustomRPG-Redeem | 兑换码 | 可选 |
| `addons/storage/` | CustomRPG-Storage | 个人仓库 | 可选 |
| `addons/trade/` | CustomRPG-Trade | 面对面交易 | 可选 |
| `addons/market/` | CustomRPG-Market | 交易行（含拍卖） | 可选 |
| `addons/shop/` | CustomRPG-Shop | 系统商店、商城、NPC 商店 | 可选 |
| `addons/lottery/` | CustomRPG-Lottery | 抽奖 | 可选 |
| `addons/dungeon/` | CustomRPG-Dungeon | 副本与战报 | 可选 |
| `addons/quest/` | CustomRPG-Quest | 通用任务与新手装备任务 | 可选 |

依赖规则：所有增补插件 `depend`（硬依赖）核心；增补插件之间只能 `softdepend`（软依赖），
并且只能调用核心公开的 `com.customrpg.api` 包。

## 环境要求

| 项目 | 版本 |
|---|---|
| 服务端 | Paper / Purpur 26.3（`api-version: '26.3'`） |
| Java | JDK 25 |
| 构建 | Gradle 9.9.3（仓库自带 Wrapper，无需全局安装） |
| 编译依赖 | `paper-api:26.3.build.273-stable` |
| 测试 | JUnit 6.1.3 |

## 构建

Windows：

```bat
gradlew.bat build
```

Linux / macOS：

```bash
./gradlew build
```

产物位置：

```text
core/build/libs/CustomRPG-Core-<版本>.jar
addons/<插件>/build/libs/CustomRPG-<插件>-<版本>.jar
```

把所有 jar 放入服务器 `plugins/` 目录；核心必装，增补插件按需安装。

## 命令与权限

主命令 `/crpg`（别名 `/rpg`）。所有增补插件的子命令都挂在 `/crpg` 下。
当前骨架只实现 `/crpg help` 与 `/crpg version`，其余子命令随任务实现。

权限节点（`default` 为默认值）：

| 权限 | 默认 | 用途 |
|---|---|---|
| `customrpg.use` | true | 个人面板、HUD、待领取箱、流水查询 |
| `customrpg.craft` | true | 制作、升阶、镶嵌、分解 |
| `customrpg.storage` | true | 个人仓库 |
| `customrpg.shop` | true | 系统商店、点券商城 |
| `customrpg.trade` | true | 面对面交易 |
| `customrpg.market` | true | 交易行 |
| `customrpg.pay.gold` | true | 金币转账 |
| `customrpg.trade.points` | false | 点券转账 / 交易 / 交易行 |
| `customrpg.redeem` | true | 兑换码 |
| `customrpg.dungeon` | true | 进入副本 |
| `customrpg.combo.edit` | false | 编辑连招 |
| `customrpg.lottery` | true | 抽奖页面 |
| `customrpg.storage.vip1` / `vip2` | false | 仓库第 6 / 7 号权限槽 |
| `customrpg.admin` | op | 管理员总节点 |
| `customrpg.admin.reload` / `item` / `eco` / `code` / `debug` / `vital` / `audit` / `lottery` | op | 各项管理功能 |

完整命令表见 `docs/COMMANDS_AND_PERMISSIONS.md`。

## 软依赖（可选前置插件）

| 插件 | 用途 |
|---|---|
| CraftEngine | 自定义物品、伤害飘字、血条缩放 |
| MythicMobs | 自定义怪物与技能 |
| WorldGuard | 区域判定（污染区等） |
| packetevents | 侧边 HUD 绘制 |
| PlaceholderAPI | 变量占位符（`crpg_*`） |
| LuckPerms | 权限与 VIP 仓库槽 |
| BetterModel | 动作模型 |
| Vault | 经济桥接 |

全部为软依赖：未安装时对应功能自动关闭，核心与其余玩法不受影响。

## 文档

- `docs/ARCHITECTURE.md`：模块划分与依赖关系
- `docs/COMMANDS_AND_PERMISSIONS.md`：命令与权限清单
- `CHANGELOG.md`：版本记录
- `CONTRIBUTING.md`：参与开发
- `SECURITY.md`：安全问题报告方式

## 仓库结构

```text
minecraft-customrpg/
├─ core/                 CustomRPG-Core
├─ addons/               13 个增补插件
├─ gradle/wrapper/       Gradle Wrapper
├─ docs/                 架构与命令文档
├─ build.gradle.kts      根构建脚本（插件名、Java 25、Paper API、资源展开）
├─ settings.gradle.kts   子工程清单
└─ gradle.properties     版本参数
```

## 说明

- 本仓库不包含服务器地址、账号、密钥或数据库配置。
- `plugin.yml` 的 `name`、`main`、`depend` 属于稳定契约，不要随意修改。
- 版本号在构建时由 `${version}` 展开为工程版本。

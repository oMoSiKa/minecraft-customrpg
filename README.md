# custom-rpg · CustomRPG 插件工程骨架

北辰 rpg 子服（Purpur 26.3，Java 25）的 RPG 插件。1 个核心插件 + 13 个增补插件，都在这一个仓库里，一条命令全部编译。

依据：`d:\AI工作区\MCrpg服务器\CustomRPG-设计文档-v1.2.md`（计划书）与 `d:\AI工作区\MCrpg服务器\CustomRPG-任务包\`（任务包与决策记录）。

## 目录与插件

| 目录 | 插件名 | 入口类 | 任务 |
|---|---|---|---|
| `core/` | CustomRPG-Core | `com.customrpg.CustomRpgCorePlugin` | T01 T02 T03 T05 T08 T10 T12 T22 T23 |
| `addons/actions/` | CustomRPG-Actions | `com.customrpg.addon.actions.ActionsPlugin` | T06 T09 |
| `addons/sanity/` | CustomRPG-Sanity | `com.customrpg.addon.sanity.SanityPlugin` | T04 |
| `addons/hud/` | CustomRPG-HUD | `com.customrpg.addon.hud.HudPlugin` | T07 |
| `addons/craft/` | CustomRPG-Craft | `com.customrpg.addon.craft.CraftPlugin` | T11 |
| `addons/economy/` | CustomRPG-Economy | `com.customrpg.addon.economy.EconomyPlugin` | T13 |
| `addons/redeem/` | CustomRPG-Redeem | `com.customrpg.addon.redeem.RedeemPlugin` | T20 |
| `addons/storage/` | CustomRPG-Storage | `com.customrpg.addon.storage.StoragePlugin` | T14 |
| `addons/trade/` | CustomRPG-Trade | `com.customrpg.addon.trade.TradePlugin` | T16 |
| `addons/market/` | CustomRPG-Market | `com.customrpg.addon.market.MarketPlugin` | T21 |
| `addons/shop/` | CustomRPG-Shop | `com.customrpg.addon.shop.ShopPlugin` | T17 |
| `addons/lottery/` | CustomRPG-Lottery | `com.customrpg.addon.lottery.LotteryPlugin` | T18 |
| `addons/dungeon/` | CustomRPG-Dungeon | `com.customrpg.addon.dungeon.DungeonPlugin` | T15 |
| `addons/quest/` | CustomRPG-Quest | `com.customrpg.addon.quest.QuestPlugin` | T25 |

核心插件的模块按计划书 §7 分包：`com.customrpg.core`、`stat`、`vital`、`combat`、`item`、`gui`、`settle`、`hook`、`audit`。公开接口与事件放在 `com.customrpg.api`。

## 怎么编译

1. 装 JDK 25，把 `JAVA_HOME` 指向它。
2. 在本目录执行：

```
gradlew.bat build
```

3. 插件 jar 在每个子工程的 `build\libs\` 里，文件名形如 `CustomRPG-Core-0.1.0-SNAPSHOT.jar`。核心插件和用到的增补插件一起放进服务器的 `plugins\`。

版本：Gradle 9.9.3、Java 25、paper-api 26.3.build.273-stable、JUnit 6.1.3（见 `gradle.properties`）。

## 给执行模型的规矩（DP01 细则、DP70、DP71）

| 可以 | 不可以 |
|---|---|
| 在任务卡「所属插件」的目录里写代码和测试 | 改别的插件目录 |
| 在自己插件 `build.gradle.kts` 的「外部插件 API」两条标记之间，加计划书 §0 列出的软依赖（仓库地址与 `compileOnly`），来源写进 D3 | 改 `settings.gradle.kts`、根 `build.gradle.kts`、`gradle.properties`、构建脚本的其余部分 |
| 在 `plugin.yml` 里补命令说明以外的字段（如权限） | 改 `plugin.yml` 的 `name`、`main`、`depend` |
| 增补插件使用 `com.customrpg.api` 包 | 增补插件使用核心的其他包，或硬依赖另一个增补插件（只能软依赖） |

确需改动上面"不可以"的内容时，写进交付物 D6 疑问清单，由人工决定。

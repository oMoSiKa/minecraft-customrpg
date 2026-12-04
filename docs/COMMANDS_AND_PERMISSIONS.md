# 命令与权限

主命令：`/crpg`，别名 `/rpg`。所有子命令由对应插件注册。
当前骨架仅实现 `help` 与 `version`，其余子命令随任务落地。

## 玩家命令

| 命令 | 说明 | 权限 |
|---|---|---|
| `/crpg` | 打开个人 RPG 主面板 | `customrpg.use` |
| `/crpg hud` | 开关侧边悬浮属性面板 | `customrpg.use` |
| `/crpg craft` / `ascend` / `gem` / `salvage` | 制作 / 升阶 / 镶嵌 / 分解 | `customrpg.craft` |
| `/crpg storage` | 打开个人仓库 | `customrpg.storage` |
| `/crpg claim` | 打开待领取箱 | `customrpg.use` |
| `/crpg shop [id]` / `mall` | 系统商店 / 点券商城 | `customrpg.shop` |
| `/crpg trade [玩家]` | 发起面对面交易 | `customrpg.trade` |
| `/crpg market` | 打开交易行 | `customrpg.market` |
| `/crpg pay [玩家] [gold\|points] [金额]` | 玩家转账 | `customrpg.pay.gold` / `customrpg.trade.points` |
| `/crpg redeem [兑换码]` | 核销兑换码 | `customrpg.redeem` |
| `/crpg ledger (页码)` | 查询个人资金与交易流水 | `customrpg.use` |
| `/crpg dungeon` / `list` | 副本列表与进入 | `customrpg.dungeon` |
| `/crpg dungeon record [id]` | 副本纪录与个人历史 | `customrpg.use` |
| `/crpg combo` | 连招编排界面 | `customrpg.combo.edit` |
| `/crpg lottery` / `list` | 抽奖总览与奖池 | `customrpg.lottery` |
| `/crpg lottery draws (页码)` | 个人抽奖记录 | `customrpg.lottery` |
| `/crpg party` | 副本组队（最多 8 人） | 由 Dungeon 插件定义 |
| `/crpg quest` | 任务面板 | 由 Quest 插件定义 |

## 管理员命令

| 命令 | 权限 |
|---|---|
| `/crpg admin reload` | `customrpg.admin.reload` |
| `/crpg admin give [玩家] [物品id] (数量)` | `customrpg.admin.item` |
| `/crpg admin eco [give\|take\|set] [玩家] [gold\|points] [数额]` | `customrpg.admin.eco` |
| `/crpg admin code gen ...` / `disable [批次]` | `customrpg.admin.code` |
| `/crpg admin debug damage` | `customrpg.admin.debug` |
| `/crpg admin sanity set [玩家] [数值]` | `customrpg.admin.vital` |
| 审计查询（格式由 Audit 模块定义） | `customrpg.admin.audit` |
| 奖池开关、权重、保底管理 | `customrpg.admin.lottery` |

## 权限节点默认值

| 权限 | 默认 | 说明 |
|---|---|---|
| `customrpg.use` | true | 个人面板、HUD、待领取箱、流水 |
| `customrpg.craft` | true | 制作、升阶、镶嵌、分解 |
| `customrpg.storage` | true | 个人仓库 |
| `customrpg.shop` | true | 商店与商城 |
| `customrpg.trade` | true | 面对面交易 |
| `customrpg.market` | true | 交易行 |
| `customrpg.pay.gold` | true | 金币转账 |
| `customrpg.trade.points` | false | 点券转账、交易与交易行（双方均需） |
| `customrpg.redeem` | true | 兑换码 |
| `customrpg.dungeon` | true | 进入副本 |
| `customrpg.combo.edit` | false | 编辑连招 |
| `customrpg.lottery` | true | 抽奖页面 |
| `customrpg.storage.vip1` | false | 仓库第 6 号权限槽 |
| `customrpg.storage.vip2` | false | 仓库第 7 号权限槽 |
| `customrpg.admin` | op | 管理员总节点（含下列子节点） |
| `customrpg.admin.reload` | op | 热重载配置 |
| `customrpg.admin.item` | op | 发放 RPG 物品 |
| `customrpg.admin.eco` | op | 调整余额 |
| `customrpg.admin.code` | op | 兑换码管理 |
| `customrpg.admin.debug` | op | 调试输出 |
| `customrpg.admin.vital` | op | 调试生命/理智 |
| `customrpg.admin.audit` | op | 查询审计 |
| `customrpg.admin.lottery` | op | 奖池管理 |

> 权限由 LuckPerms 等权限插件授予；`default` 只是未安装权限插件时的回退值。

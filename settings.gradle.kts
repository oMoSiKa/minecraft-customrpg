// CustomRPG 工程：1 个核心插件 + 13 个增补插件（DP70、DP73）。
// 执行模型不得修改本文件（DP01 细则）。
rootProject.name = "minecraft-customrpg"

include("core")

val addons = listOf(
    "actions", "sanity", "hud", "craft", "economy", "redeem", "storage",
    "trade", "market", "shop", "lottery", "dungeon", "quest",
)
addons.forEach { name ->
    include(name)
    project(":$name").projectDir = file("addons/$name")
}

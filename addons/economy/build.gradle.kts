// CustomRPG-Economy（增补插件：转账、排行、管理员加减钱、Vault 桥接，任务 T13）构建脚本。只依赖核心（DP70、DP71）。
// 执行模型只能在下面「外部插件 API」两条标记之间，添加计划书 §0 列出的软依赖
// 的仓库地址与 compileOnly 依赖，并在交付物 D3 写明来源。其余内容不得修改（DP01 细则）。
// 增补插件之间只能软依赖，不得在这里依赖其他增补插件（DP71）。

dependencies {
    "compileOnly"(project(":core"))
}

// ==== 外部插件 API 开始 ====
repositories {
}
dependencies {
}
// ==== 外部插件 API 结束 ====

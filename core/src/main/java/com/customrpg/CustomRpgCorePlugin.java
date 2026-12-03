package com.customrpg;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * CustomRPG-Core 入口。
 *
 * <p>各模块由任务卡实现：core 底座 T01、stat T02、vital T03、combat T05、item T08、gui T10、
 * settle T12、hook T22、audit T23。增补插件只能使用 {@code com.customrpg.api} 包。
 */
public final class CustomRpgCorePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }
}

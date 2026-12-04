package com.customrpg;

import com.customrpg.core.CrpgCommand;
import java.util.Objects;
import org.bukkit.command.PluginCommand;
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
        PluginCommand command = Objects.requireNonNull(
                getCommand("crpg"), "plugin.yml 未声明 crpg 命令");
        CrpgCommand executor = new CrpgCommand(this);
        command.setExecutor(executor);
        command.setTabCompleter(executor);
        getLogger().info("CustomRPG-Core " + getPluginMeta().getVersion() + " 已启用（工程骨架）");
    }

    @Override
    public void onDisable() {
        getLogger().info("CustomRPG-Core 已关闭");
    }
}

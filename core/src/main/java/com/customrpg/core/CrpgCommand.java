package com.customrpg.core;

import java.util.List;
import java.util.Locale;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

/**
 * {@code /crpg} 主命令骨架。
 *
 * <p>只提供帮助与版本信息；各玩法子命令由对应插件在后续任务中注册（DP71）。
 */
public final class CrpgCommand implements CommandExecutor, TabCompleter {

    private static final List<String> SUBCOMMANDS = List.of(
            "help", "version", "hud", "craft", "ascend", "gem", "salvage", "storage", "claim",
            "shop", "mall", "trade", "market", "pay", "redeem", "ledger", "dungeon", "combo",
            "lottery", "party", "quest", "admin");

    private final JavaPlugin plugin;

    public CrpgCommand(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            String @NotNull [] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sendHelp(sender, label);
            return true;
        }
        if (args[0].equalsIgnoreCase("version")) {
            sender.sendMessage(Component.text(
                    plugin.getName() + " " + plugin.getPluginMeta().getVersion(),
                    NamedTextColor.AQUA));
            return true;
        }
        sender.sendMessage(Component.text("未知子命令：", NamedTextColor.RED)
                .append(Component.text(args[0], NamedTextColor.WHITE))
                .append(Component.text("，输入 /" + label + " help 查看帮助。", NamedTextColor.GRAY)));
        return true;
    }

    @Override
    public @NotNull List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String alias,
            String @NotNull [] args) {
        if (args.length != 1) {
            return List.of();
        }
        String prefix = args[0].toLowerCase(Locale.ROOT);
        return SUBCOMMANDS.stream().filter(name -> name.startsWith(prefix)).toList();
    }

    private void sendHelp(CommandSender sender, String label) {
        sender.sendMessage(Component.text("CustomRPG 命令帮助", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("/" + label + " help", NamedTextColor.YELLOW)
                .append(Component.text("  显示本帮助", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/" + label + " version", NamedTextColor.YELLOW)
                .append(Component.text("  显示插件版本", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text(
                "玩法子命令由各增补插件注册；当前为工程骨架，玩法尚未实现。", NamedTextColor.DARK_GRAY));
    }
}

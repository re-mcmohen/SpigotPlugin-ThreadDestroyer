package top.mcmohen.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class DcfgCommand implements CommandExecutor, TabCompleter {
    private final JavaPlugin plugin;
    private final Set<String> toggleKeys;

    public DcfgCommand(JavaPlugin plugin) {
        this.plugin = plugin;
        this.toggleKeys = new HashSet<>(Arrays.asList("chest", "trapped_chest", "barrel", "ender_chest", "shulker_box", "random_mode", "send_message"));
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        if (!sender.hasPermission("threadDestroyer.op")) {
            sender.sendMessage("你没有权限使用此命令！");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§e用法: /dcfg" + " set <ticks> | toggle <key>");
            return true;
        }

        String subcommand = args[0].toLowerCase();
        switch (subcommand) {
            case "set":
                handleSet(sender, args, label);
                break;
            case "toggle":
                handleToggle(sender, args, label);
                break;
            default:
                sender.sendMessage("§c未知的子命令！可用子命令有: set, toggle");
                break;
        }
        return true;
    }

    // set只设置tick并写入config且立刻生效
    private void handleSet(CommandSender sender, String[] args, String label){
        if (args.length != 2) {
            sender.sendMessage("§e用法: /dcfg set <ticks>");
            return;
        }
        try {
            int ticks = Integer.parseInt(args[1]);
            if (ticks < 1) {
                sender.sendMessage("§c阻塞时间必须大于0！");
                return;
            } else if (ticks > 6000) {
                sender.sendMessage("30s以上太长了，别搞事！");
                return;
            }
            plugin.getConfig().set("ticks", ticks);
            plugin.saveConfig();
            plugin.reloadConfig();
            sender.sendMessage("§a已将阻塞时间设置为 " + ChatColor.GOLD + ticks + " tick(s)！");
        } catch (NumberFormatException e) {
            sender.sendMessage("§c无效的数字格式！");
        }
    }

    // toggle切换对应key的布尔值并写入config且立刻生效
    private void handleToggle(CommandSender sender, String[] args, String label){
        if (args.length != 2) {
            sender.sendMessage("§e用法: /dcfg toggle <key>");
            return;
        }
        String key = args[1];
        if (!toggleKeys.contains(key)) {
            sender.sendMessage("§c无效的key！可用key有: " + String.join(", ", toggleKeys));
            return;
        }

        key = "containers." + key; // 配置文件中的完整路径

        boolean current = plugin.getConfig().getBoolean(key, false);
        boolean next = !current;
        plugin.getConfig().set(key, next);
        plugin.saveConfig();
        plugin.reloadConfig();
        sender.sendMessage("已将" + ChatColor.GREEN + key + ChatColor.WHITE + "设置为 " + (next ? ChatColor.GREEN + "True" : ChatColor.RED + "False"));
    }

    // 实现tab补全
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("threadDestroyer.op")) return Collections.emptyList();

        List<String> subs = Arrays.asList("set", "toggle");
        if (args.length == 1) {
            String start = args[0].toLowerCase(Locale.ROOT);
            List<String> out = new ArrayList<>();
            for (String s : subs) if (s.startsWith(start)) out.add(s);
            return out;
        } else if (args.length == 2) {
            String sub = args[0].toLowerCase(Locale.ROOT);
            String start = args[1].toLowerCase(Locale.ROOT);
            List<String> out = new ArrayList<>();
            if ("toggle".equals(sub)) {
                for (String k : toggleKeys) if (k.startsWith(start)) out.add(k);
            } else if ("set".equals(sub)) {
                // 常见 ticks 建议
                for (String s : Arrays.asList("1", "20", "40", "100")) if (s.startsWith(start)) out.add(s);
            }
            return out;
        }
        return Collections.emptyList();
    }
}

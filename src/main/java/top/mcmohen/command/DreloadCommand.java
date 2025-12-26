package top.mcmohen.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public class DreloadCommand implements CommandExecutor {
    private final JavaPlugin plugin;

    public DreloadCommand(JavaPlugin plugin){
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("threadDestroyer.op")){
            sender.sendMessage("你没有权限执行此命令！");
            return true;
        }

        try {
            plugin.reloadConfig();
            sender.sendMessage("§a配置已热重载。");
        } catch (Exception ex) {
            sender.sendMessage("§c重载配置时发生错误，请查看控制台。");
            plugin.getLogger().severe("配置重载失败: " + ex.getMessage());
        }
        return true;
    }
}

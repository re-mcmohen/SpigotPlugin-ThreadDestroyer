package top.mcmohen.command;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandExecutor;

public class DhelpCommand implements CommandExecutor {
    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        sender.sendMessage("线程阻塞者插件帮助菜单：");
        sender.sendMessage(ChatColor.GREEN + "/dstart" + ChatColor.WHITE + " - 启动线程阻塞者");
        sender.sendMessage(ChatColor.GREEN + "/dstop" + ChatColor.WHITE + " - 停止线程阻塞者");
        sender.sendMessage(ChatColor.GREEN + "/dcfg" + ChatColor.WHITE + " - 配置线程阻塞者");
        sender.sendMessage(ChatColor.GREEN + "/dlist" + ChatColor.WHITE + " - 列出会被阻塞的容器");
        sender.sendMessage(ChatColor.GREEN + "/dhelp" + ChatColor.WHITE + " - 显示帮助菜单");
        return true;
    }
}

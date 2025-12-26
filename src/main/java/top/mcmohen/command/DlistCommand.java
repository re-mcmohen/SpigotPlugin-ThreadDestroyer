package top.mcmohen.command;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import top.mcmohen.controller.ChestBlockerController;

public class DlistCommand implements CommandExecutor {
    private final Plugin plugin;
    private final ChestBlockerController controller;

    public DlistCommand(Plugin plugin, ChestBlockerController controller){
        this.plugin = plugin;
        this.controller = controller;
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        boolean cfgChest = plugin.getConfig().getBoolean("containers.chest", true);
        boolean cfgTrapped = plugin.getConfig().getBoolean("containers.trapped_chest", true);
        boolean cfgBarrel = plugin.getConfig().getBoolean("containers.barrel", true);
        boolean cfgEnder = plugin.getConfig().getBoolean("containers.ender_chest", true);
        boolean cfgShulker = plugin.getConfig().getBoolean("containers.shulker_box", true);

        if (controller.isEnabled()) sender.sendMessage(ChatColor.GOLD + "线程阻塞者当前状态：" + ChatColor.GREEN + "开启");
        else sender.sendMessage(ChatColor.GOLD + "线程阻塞者当前状态：" + ChatColor.RED + "关闭");

        if (cfgChest) sender.sendMessage("普通箱子：" + ChatColor.GREEN + "True");
        else sender.sendMessage("普通箱子：" + ChatColor.RED + "False");

        if (cfgTrapped) sender.sendMessage("陷阱箱：" + ChatColor.GREEN + "True");
        else sender.sendMessage("陷阱箱：" + ChatColor.RED + "False");

        if (cfgBarrel) sender.sendMessage("桶：" + ChatColor.GREEN + "True");
        else sender.sendMessage("桶：" + ChatColor.RED + "False");

        if (cfgEnder) sender.sendMessage("末影箱：" + ChatColor.GREEN + "True");
        else sender.sendMessage("末影箱：" + ChatColor.RED + "False");

        if (cfgShulker) sender.sendMessage("潜影盒：" + ChatColor.GREEN + "True");
        else sender.sendMessage("潜影盒：" + ChatColor.RED + "False");

        return true;
    }
}

package top.mcmohen.threadDestroyer;

import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import top.mcmohen.command.*;
import top.mcmohen.controller.ChestBlockerController;
import top.mcmohen.event.ChestOpenListener;

public final class ThreadDestroyer extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getLogger().info("线程阻塞者启动");
        saveDefaultConfig();

        // 注册命令
        ChestBlockerController controller = new ChestBlockerController(this);
        this.getCommand("dstart").setExecutor(new DStartCommand(controller));
        this.getCommand("dstop").setExecutor(new DStopCommand(controller));
        this.getCommand("dhelp").setExecutor(new DhelpCommand());
        this.getCommand("dlist").setExecutor(new DlistCommand(this, controller));
        this.getCommand("dcfg").setExecutor(new DcfgCommand(this));
        this.getCommand("dreload").setExecutor(new DreloadCommand(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        HandlerList.unregisterAll(this);
        getLogger().info("线程阻塞者关闭");
    }
}

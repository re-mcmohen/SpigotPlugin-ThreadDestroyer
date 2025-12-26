package top.mcmohen.controller;

import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import top.mcmohen.event.ChestBlocker;
import top.mcmohen.event.ChestOpenListener;

public class ChestBlockerController {
    private final JavaPlugin plugin;
    private ChestOpenListener listener;
    private boolean enabled = false;

    public ChestBlockerController(JavaPlugin plugin) {
        this.plugin = plugin;
        this.listener = new ChestOpenListener(plugin);
    }

    public synchronized boolean enable() {
        if (enabled)
            return false;
        Bukkit.getPluginManager().registerEvents(listener, plugin);
        enabled = true;
        return true;
    }

    public synchronized boolean disable() {
        if (!enabled)
            return false;
        HandlerList.unregisterAll(listener);
        enabled = false;
        // 创建新的 listener 以避免重复注销已注销实例带来的问题
        this.listener = new ChestOpenListener(plugin);
        return true;
    }

    public synchronized boolean isEnabled() {
        return enabled;
    }
}

package top.mcmohen.event;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.BlockState;
import org.bukkit.block.DoubleChest;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class ChestOpenListener implements Listener {
    private final JavaPlugin plugin;

    public ChestOpenListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryOpen(InventoryOpenEvent event) {
        Inventory inventory = event.getInventory();
        // 不同容器类型
        boolean isChest = false;
        boolean isTrapped = false;
        boolean isBarrel = false;
        boolean isEnder = false;
        boolean isShulker = false;

        // Ender chest opens as InventoryType.ENDER_CHEST
        if (inventory.getType() == org.bukkit.event.inventory.InventoryType.ENDER_CHEST) {
            isEnder = true;
        }

        Object holder = inventory.getHolder();
        if (holder instanceof DoubleChest) {
            // 双箱子：检查其任意一侧（通常两侧类型相同）
            DoubleChest dc = (DoubleChest) holder;
            BlockState side = (BlockState) dc.getLeftSide();
            Material m = side.getType();
            String name = m.name();
            if (m == Material.CHEST) isChest = true;
            if (m == Material.TRAPPED_CHEST) isTrapped = true;
            // 双箱子不会是桶或潜影盒，保持其他判断以防万一
            if (name.endsWith("_SHULKER_BOX") || name.equals("SHULKER_BOX")) isShulker = true;
        } else if (holder instanceof BlockState) {
            BlockState bs = (BlockState) holder;
            Material m = bs.getType();
            String name = m.name();
            if (m == Material.CHEST) isChest = true;
            if (m == Material.TRAPPED_CHEST) isTrapped = true;
            if (m == Material.BARREL) isBarrel = true;
            if (name.endsWith("_SHULKER_BOX") || name.equals("SHULKER_BOX")) isShulker = true;
        }

        // Read config switches
        boolean cfgChest = plugin.getConfig().getBoolean("containers.chest", true);
        boolean cfgTrapped = plugin.getConfig().getBoolean("containers.trapped_chest", true);
        boolean cfgBarrel = plugin.getConfig().getBoolean("containers.barrel", true);
        boolean cfgEnder = plugin.getConfig().getBoolean("containers.ender_chest", true);
        boolean cfgShulker = plugin.getConfig().getBoolean("containers.shulker_box", true);
        boolean cfgRandom = plugin.getConfig().getBoolean("containers.random_mode", false);
        boolean cfgSend = plugin.getConfig().getBoolean("containers.send_message", false);

        // 判断是否阻塞
        boolean shouldBlock = (isChest && cfgChest) || (isTrapped && cfgTrapped) || (isBarrel && cfgBarrel) || (isEnder && cfgEnder) || (isShulker && cfgShulker);
        if (!shouldBlock)
            return;

        // Get ticks from config (default 20)
        int ticks = plugin.getConfig().getInt("ticks", 20);

        Player player = null;
        if (event.getPlayer() instanceof Player)
            player = (Player) event.getPlayer();

        // 创建ChestBlocker任务，以便event调度器可以管理该任务
        ChestBlocker cb = new ChestBlocker(player, inventory, ticks);
        Bukkit.getPluginManager().callEvent(cb);
        if (cb.isCancelled())
            return;

        // 执行线程阻塞
        if (cfgRandom) {
            // 随机阻塞时间，范围为1到配置的ticks
            int randomTicks = 1 + (int) (Math.random() * cb.getTicks());
            cb.setTicks(randomTicks);
        }
        long millis = cb.getTicks() * 50L;
        try {
            // 发送消息给玩家（线程阻塞时间）
            if (player != null && cfgSend)
                player.sendMessage(ChatColor.GREEN + Thread.currentThread().getName() + ChatColor.WHITE + " 阻塞 " + ChatColor.GOLD + cb.getTicks() + "ticks");
            Thread.sleep(millis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        } finally {
            if (player != null && cfgSend)
                player.sendMessage(ChatColor.GREEN + Thread.currentThread().getName() + ChatColor.WHITE + " 阻塞结束");
        }
    }
}


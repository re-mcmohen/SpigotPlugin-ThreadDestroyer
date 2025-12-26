package top.mcmohen.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import javax.annotation.Nullable;

public class ChestBlocker extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();

    private boolean cancelled;
    private @Nullable Player player; // 玩家
    private Inventory inventory; // 玩家打开的容器
    private int ticks;

    /**
     * @params player
     * @params inventory
     * @params ticks 阻塞时间，单位为ticks
     */
    public ChestBlocker(@Nullable Player player, Inventory inventory, int ticks) {
        this.player = player;
        this.inventory = inventory;
        this.ticks = ticks;
        this.cancelled = false;
    }

    public @Nullable Player getPlayer(){
        return player;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public int getTicks(){
        return ticks;
    }

    /**
     * * 设置阻塞时间
     */
    public void setTicks(int ticks) {
        this.ticks = ticks;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

}

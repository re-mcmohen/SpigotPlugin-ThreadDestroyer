package top.mcmohen.command;

import org.bukkit.command.CommandExecutor;
import top.mcmohen.controller.ChestBlockerController;

public class DStartCommand implements CommandExecutor {
    private final ChestBlockerController controller;

    public DStartCommand(ChestBlockerController controller) {
        this.controller = controller;
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        boolean ok = controller.enable();
        if (ok) {
            sender.sendMessage("线程阻塞者现在成功开启！");
        } else {
            sender.sendMessage("线程阻塞者已经是开启状态，无需重复开启！");
        }
        return true;
    }
}

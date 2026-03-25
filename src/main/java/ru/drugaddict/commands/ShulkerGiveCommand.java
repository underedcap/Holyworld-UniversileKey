package ru.drugaddict.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import ru.drugaddict.Manager.ShulkerGen;

public class ShulkerGiveCommand implements CommandExecutor {

    private final ShulkerGen sgen;

    public ShulkerGiveCommand(ShulkerGen sgen){
        this.sgen = sgen;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            return true;
        }

        ItemStack item = sgen.CreateShulker();
        PlayerInventory inventory = player.getInventory();
        inventory.addItem(item)
                .forEach((i, is) -> player.getWorld().dropItem(player.getLocation(),is));

        return true;
    }
}

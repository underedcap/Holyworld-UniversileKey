package ru.drugaddict.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import ru.drugaddict.Manager.KeyGenerator;

public class KeyGiveCommand implements CommandExecutor {
    private final KeyGenerator keygen;

    public KeyGiveCommand(KeyGenerator keygen) {
        this.keygen = keygen;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player p)){
            return true;
        }

        ItemStack item = keygen.CreateKey();
        PlayerInventory inventory = p.getInventory();
        inventory.addItem(item)
                .forEach((i, is) -> p.getWorld().dropItem(p.getLocation(),is));


        return true;
  }
}

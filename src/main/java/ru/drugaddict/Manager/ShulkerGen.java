package ru.drugaddict.Manager;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class ShulkerGen {

    private final NamespacedKey nsp;

    public ShulkerGen(JavaPlugin plugin){
        this.nsp = new NamespacedKey(plugin, "shulker_give");
    }

    public ItemStack CreateShulker(){
        ItemStack item = new ItemStack(Material.BLACK_SHULKER_BOX);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(ChatColor.AQUA+"Шалкер Для Универсального ключа");

        final List<String> loree = new ArrayList<>();
        loree.add(ChatColor.GOLD+"Поставьте его в место");
        loree.add(ChatColor.GOLD+"Потом откройте уникальным ключем");
        meta.setLore(loree);

        meta.addEnchant(Enchantment.DURABILITY,1, true);
        meta.setLore(loree);

        meta.addItemFlags(ItemFlag.HIDE_PLACED_ON);

        PersistentDataContainer pds = meta.getPersistentDataContainer();

        pds.set(nsp, PersistentDataType.BYTE, (byte) 1);
        item.setItemMeta(meta);
        return item;
    }

}

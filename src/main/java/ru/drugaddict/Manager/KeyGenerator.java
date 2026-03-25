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

public class KeyGenerator {

    private final NamespacedKey key;

    public KeyGenerator(JavaPlugin plugin) {
        this.key = new NamespacedKey(plugin, "universal_key");
    }

    public ItemStack CreateKey() {
        ItemStack item = new ItemStack(Material.TRIPWIRE_HOOK);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(ChatColor.GOLD + "Универсальный ключ");

        final List<String> lore = new ArrayList<>();
        lore.add(ChatColor.GRAY + "Универсальный ключ можно использовать");
        lore.add(ChatColor.GRAY + "для открытия серверных монументов");
        lore.add(ChatColor.GRAY + "и чтобы призвать босса");
        meta.setLore(lore);

        meta.addEnchant(Enchantment.LOOT_BONUS_BLOCKS, 1, true);

        meta.addItemFlags(ItemFlag.HIDE_PLACED_ON);

        PersistentDataContainer pds = meta.getPersistentDataContainer();

        pds.set(key, PersistentDataType.BYTE, (byte) 1);
        item.setItemMeta(meta);
        return item;
    }
}

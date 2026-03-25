package ru.drugaddict.listener;


import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public class KeyPlaceListener implements Listener {
    private final NamespacedKey key;
    public KeyPlaceListener(JavaPlugin plugin){
        this.key = new NamespacedKey(plugin, "universal_key");
    }
    @EventHandler(priority = EventPriority.LOWEST)
    public void onKeyPlaceEvent(BlockPlaceEvent block) {
        ItemStack item = block.getItemInHand();
        if (item == null) {
            return;
        }
        if (item.getType() != Material.TRIPWIRE_HOOK) {
            return;
        }
        if (!item.hasItemMeta()){
            return;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null){
            return;
        }
        if (meta.getPersistentDataContainer().has(key, PersistentDataType.BYTE)){
            block.setCancelled(true);
        }

    }

}

package ru.drugaddict.listener;

import org.bukkit.NamespacedKey;
import org.bukkit.block.TileState;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public class ShulkerPlaceListener implements Listener {
    private final NamespacedKey shulker;

    public ShulkerPlaceListener(JavaPlugin plugin) {
        this.shulker = new NamespacedKey(plugin, "shulker_give");
    }

    @EventHandler

    public void onPlace(BlockPlaceEvent event){
        ItemStack item = event.getItemInHand();

        if (item == null || !item.hasItemMeta()){
            return;
        }

        ItemMeta meta = item.getItemMeta();

        if (!meta.getPersistentDataContainer().has(shulker, PersistentDataType.BYTE)) return;

        if (!(event.getBlockPlaced().getState() instanceof TileState state)) return;
        state.getPersistentDataContainer().set(shulker, PersistentDataType.BYTE, (byte) 1);
        state.update();

    }

}

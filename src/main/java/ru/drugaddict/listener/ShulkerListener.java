package ru.drugaddict.listener;

import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.TileState;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import ru.drugaddict.Manager.ShulkerGen;

import java.util.Random;

public class ShulkerListener implements Listener {
    private final NamespacedKey key;
    private final NamespacedKey shulker;

    public ShulkerListener(JavaPlugin plugin, ShulkerGen shulkerKey) {
        this.key = new NamespacedKey(plugin, "universal_key");
        this.shulker = new NamespacedKey(plugin, "shulker_give");
    }

    @EventHandler(priority = EventPriority.HIGH)

    public void onInteract(PlayerInteractEvent interact) {
        if (interact.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        Block block = interact.getClickedBlock();
        if (block == null) return;

        if (!(block.getState() instanceof TileState state)) return;

        if (!state.getPersistentDataContainer().has(shulker, PersistentDataType.BYTE)) return;

        ItemStack item = interact.getItem();
            boolean haskey = false;
            if (item != null && item.hasItemMeta()) {
                ItemMeta meta = item.getItemMeta();
                haskey = meta.getPersistentDataContainer().has(key, PersistentDataType.BYTE);
            }

            if (!haskey) {
                interact.setCancelled(true);
                interact.getPlayer().sendMessage(ChatColor.RED + "Нужен уникальный ключ, чтобы открыть этот шалкер!");
                return;
            }
            if (item.getType() != Material.TRIPWIRE_HOOK) {
                interact.setCancelled(true);
                interact.getPlayer().sendMessage(ChatColor.RED + "Нужен уникальный ключ!");
                return;
            }
            if (item.getAmount() > 1) {
                item.setAmount(item.getAmount() - 1);
            }else{
                interact.getPlayer().getInventory().setItemInMainHand(null);
            }

            state.getPersistentDataContainer().remove(shulker);
            state.update();
            interact.getPlayer().sendMessage(ChatColor.GREEN + "Вы открыли данж!");

        float randomPitch = 1.0f + (float)Math.random();
        int randomCount = 40 + (int)(Math.random() * (100 - 40));
            interact.getPlayer().playSound(interact.getPlayer().getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, SoundCategory.PLAYERS, 1.0f, randomPitch );

        World world = block.getWorld();
        Location loc = block.getLocation().add(0.5,0.5,0.5);


        world.spawnParticle(Particle.CAMPFIRE_SIGNAL_SMOKE, loc,randomCount,0.5,0.5,0.5
                ,0.2);
    }

    }

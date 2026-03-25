package ru.drugaddict.listener;

import org.bukkit.block.Chest;
import org.bukkit.entity.minecart.StorageMinecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.LootGenerateEvent;
import ru.drugaddict.Manager.KeyGenerator;

public class MonumentsListener implements Listener {
    private final KeyGenerator keyg;

    public MonumentsListener(KeyGenerator keyg){
        this.keyg = keyg;
    }

    @EventHandler
    public void loot(LootGenerateEvent event) {
        if (!(event.getInventoryHolder() instanceof Chest) &&
                !(event.getInventoryHolder() instanceof StorageMinecart)) {
            return;
        }

        if (Math.random() < 0.5) {
            event.getLoot().add(keyg.CreateKey());
        }
    }



}

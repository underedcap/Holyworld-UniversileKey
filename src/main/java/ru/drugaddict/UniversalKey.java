        package ru.drugaddict;

        import org.bukkit.plugin.java.JavaPlugin;
        import ru.drugaddict.Manager.KeyGenerator;
        import ru.drugaddict.Manager.ShulkerGen;
        import ru.drugaddict.commands.KeyGiveCommand;
        import ru.drugaddict.commands.ShulkerGiveCommand;
        import ru.drugaddict.listener.KeyPlaceListener;
        import ru.drugaddict.listener.MonumentsListener;
        import ru.drugaddict.listener.ShulkerListener;
        import ru.drugaddict.listener.ShulkerPlaceListener;

        public final class UniversalKey extends JavaPlugin {

            private KeyGenerator keygen;
            private ShulkerGen shgen;




            @Override
            public void onEnable() {
                this.keygen = new KeyGenerator(this);
                this.shgen = new ShulkerGen(this);
                getServer().getLogger().info("Plugin Universle items is enable");

                getServer().getPluginManager().registerEvents(new MonumentsListener(keygen), this);
                getServer().getPluginManager().registerEvents(new ShulkerListener(this, shgen),this);
                getServer().getPluginManager().registerEvents(new KeyPlaceListener(this), this);
                getServer().getPluginManager().registerEvents(new ShulkerPlaceListener(this), this);

                getCommand("keygive").setExecutor(new KeyGiveCommand(keygen));
                getCommand("shulkergive").setExecutor(new ShulkerGiveCommand(shgen) );
            }

            @Override
            public void onDisable() {
                getServer().getLogger().info("Plugin Universle items is disable");
            }
        }

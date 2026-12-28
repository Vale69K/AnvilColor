package de.vale.anvilcolor;

import org.bukkit.plugin.java.JavaPlugin;

public final class AnvilColorPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new AnvilRenameListener(), this);
    }
}

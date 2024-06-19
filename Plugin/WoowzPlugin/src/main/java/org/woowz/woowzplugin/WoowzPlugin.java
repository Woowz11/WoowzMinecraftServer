package org.woowz.woowzplugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.woowz.woowzplugin.TypaiaScatinaScript;

public final class WoowzPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new PlayerJoinClass(), this);
        TypaiaScatinaScript.sex("server");
    }

    @Override
    public void onDisable() {

    }
}

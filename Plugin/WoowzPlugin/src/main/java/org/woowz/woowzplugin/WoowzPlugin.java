package org.woowz.woowzplugin;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import co.aikar.commands.BukkitCommandManager;
import org.woowz.woowzplugin.commands.WCommandExplosion;
import org.woowz.woowzplugin.commands.WCommandSetSpeed;

public final class WoowzPlugin extends JavaPlugin {
    public ServerData SD;
    @Override
    public void onEnable() {
        Functions.PluginDescription = getDescription();
        getServer().getPluginManager().registerEvents(new Events(), this);
        Functions.PrintConsole("WoowzPlugin loaded! Version: "+Functions.GetPluginVersion());
        SD = new ServerData();
        SD.LoadData();

        LoadCommands(this);

        /*getServer().getScheduler().runTaskTimer(this, new BukkitRunnable() {
            @Override
            public void run() {
                Events.Update();
            }
        }, 0L, 1L);*/

        RandomEventsWorld.LoadFunctions();

        //Functions.ExecuteCommand("world load lobby");

        Functions.CreateFile("F:\\WoowzMinecraftServer\\Server\\plugins\\WoowzPlugin\\test.txt","hi!");
    }

    @Override
    public void onDisable() {
        SD.UnloadData();
        Functions.PrintConsole("WoowzPlugin disabled!");
    }

    public void LoadCommands(JavaPlugin plg){
        BukkitCommandManager manager = new BukkitCommandManager(plg);
        manager.registerCommand(new WCommandExplosion());
        manager.registerCommand(new WCommandSetSpeed());
    }
}

package org.woowz.woowzplugin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerJoinClass implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        TypaiaScatinaScript.sex(event.getPlayer().getName());
    }

    @EventHandler
    public void BlockBroken(BlockBreakEvent event){
        event.setDropItems(false);
        ItemStack diamond = new ItemStack(Material.DIAMOND);
        event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(),diamond);
    }
}

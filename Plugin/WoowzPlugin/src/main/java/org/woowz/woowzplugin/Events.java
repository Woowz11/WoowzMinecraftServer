package org.woowz.woowzplugin;

import org.bukkit.damage.DamageSource;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Random;

public class Events implements Listener {

    /*Срабатывает каждый раз когда игрок заходит на сервер*/
    @EventHandler
    public void PlayerJoin(PlayerJoinEvent event){
        Functions.PrintConsole("Player join ["+event.getPlayer().getDisplayName()+"]");
        //Functions.GoToLobby(event.getPlayer());

        RandomEventsWorld.RandomEventStart(event.getPlayer(),10);
    }

    /*Срабатывает когда игрок выходит*/
    @EventHandler
    public void PlayerExit(PlayerQuitEvent event){
        Functions.PrintConsole("Player leave ["+event.getPlayer().getDisplayName()+"]");
        RandomEventsWorld.RandomEventStart(event.getPlayer(),10);
    }

    /*Срабатывает каждый раз когда игрок ломает блок*/
    @EventHandler
    public void BlockBroken(BlockBreakEvent event){
        RandomEventsWorld.RandomEventStart(event.getPlayer(),10);
    }

    /*Срабатывает каждый раз когда игрок ставит блок*/
    @EventHandler
    public void BlockPlaces(BlockPlaceEvent event){
        RandomEventsWorld.RandomEventStart(event.getPlayer(),10);
    }

    /*Срабатывает каждый раз когда игрок получает достижение или рецепт*/
    @EventHandler
    public void PlayerGetAdvancementOrRecipe(PlayerAdvancementDoneEvent event){
        RandomEventsWorld.RandomEventStart(event.getPlayer(),50);
    }

    /*Срабатывает каждый тик*/
    public static void Update(){
        Functions.PrintConsole("маты это плохо");
    }

    /*Срабатывает каждый раз когда игрок ходит*/
    public static void PlayerWalk(PlayerMoveEvent event){
        RandomEventsWorld.RandomEventStart(event.getPlayer(),2);
    }

    /*Срабатывает каждый раз когда игрок двигается*/
    @EventHandler
    public void PlayerMove(PlayerMoveEvent event){
        if (!(event.getFrom().getX() == event.getTo().getX() && event.getFrom().getZ() == event.getTo().getZ())){
            PlayerWalk(event);
        }
    }
}

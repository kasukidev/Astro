package cc.insidious.astro.patch.impl.autorespawn;

import cc.insidious.astro.config.MainConfig;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class AutoRespawnListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event){
        if(!MainConfig.AUTO_RESPAWN){
            return;
        }

        Player player = event.getEntity().getPlayer();
        player.spigot().respawn();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        if(!MainConfig.AUTO_RESPAWN){
            return;
        }

        Player player = event.getPlayer();
        if(player.isDead()){
            player.spigot().respawn();
        }
    }
}

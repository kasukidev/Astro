package cc.insidious.astro.patch.impl.autorespawn;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class AutoRespawnListener implements Listener {

    private final JavaPlugin instance;

    public AutoRespawnListener(JavaPlugin instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        Bukkit.getScheduler().runTaskLater(instance, () -> {
            if (player.isOnline() && player.isDead()) {
                player.spigot().respawn();
            }
        }, MainConfig.AUTO_RESPAWN_DELAY);
    }


    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        if(player.isDead()){
            player.spigot().respawn();
        }
    }
}

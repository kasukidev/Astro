package cc.insidious.astro.patch.impl.nofall;

import cc.insidious.astro.config.MainConfig;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class NoFallListener implements Listener {

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        if (!MainConfig.NO_FALL_DAMAGE || !(event.getEntity() instanceof Player)){
            return;
        }
        if (!event.getCause().equals(EntityDamageEvent.DamageCause.FALL)){
            return;
        }

        event.setCancelled(true);
    }
}

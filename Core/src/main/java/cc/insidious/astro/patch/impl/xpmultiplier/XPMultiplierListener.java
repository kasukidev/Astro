package cc.insidious.astro.patch.impl.xpmultiplier;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleCreateEvent;

public class XPMultiplierListener implements Listener {
    @EventHandler
    public void onEntityDeath(EntityDeathEvent event){
        if(event.getEntity() instanceof Player){
            return;
        }

        event.setDroppedExp(event.getDroppedExp() * MainConfig.EXP_MULTIPLIER_AMOUNT);
    }
}

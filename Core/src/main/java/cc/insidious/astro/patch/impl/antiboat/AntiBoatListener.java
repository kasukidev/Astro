package cc.insidious.astro.patch.impl.antiboat;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.CC;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleCreateEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class AntiBoatListener implements Listener {
    @EventHandler
    public void onVehicleCreate(VehicleCreateEvent event){
        if(!(event.getVehicle() instanceof Boat)){
            return;
        }

        event.getVehicle().remove();
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event){
        Player player = event.getPlayer();

        if(!event.hasItem() || !event.getItem().getType().name().toLowerCase().contains("boat") || (!event.getAction().equals(Action.RIGHT_CLICK_BLOCK) && !event.getAction().equals(Action.RIGHT_CLICK_AIR))){
            return;
        }

        AstroUtil.sendError(player, LangConfig.NO_BOATS);
        event.setCancelled(true);
        event.setUseItemInHand(Event.Result.DENY);
    }
}

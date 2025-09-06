package cc.insidious.astro.patch.impl.entitydupe;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.spigotmc.event.entity.EntityMountEvent;

public class EntityDupeListener implements Listener {

    @EventHandler
    public void onPortalUse(EntityPortalEvent event) {
        if (!MainConfig.ENTITY_DUPE_PATCHES || event.getEntity() instanceof Player){
            return;
        }

        event.setCancelled(true);
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (!MainConfig.ENTITY_DUPE_PATCHES || event.getEntity() == null) {
            return;
        }

        event.getEntity().setCanPickupItems(false);
    }

    @EventHandler
    public void onPlayerMount(EntityMountEvent event) {
        if (!MainConfig.ENTITY_DUPE_PATCHES || !(event.getEntity() instanceof Player)) {
            return;
        }

        Player player = (Player) event.getEntity();
        AstroUtil.sendError(player, LangConfig.NO_MOUNTING);
        event.setCancelled(true);
    }

    @EventHandler
    public void onInteractDonkey(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Horse)) return;

        Horse horse = (Horse) event.getRightClicked();
        event.setCancelled(true);
        AstroUtil.sendError(event.getPlayer(), LangConfig.NO_OPENING_HORSE_CHEST);
    }



    @EventHandler
    public void onVillagerTrade(InventoryOpenEvent event){
        if(!MainConfig.ENTITY_DUPE_PATCHES || !event.getInventory().getType().equals(InventoryType.MERCHANT)){
            return;
        }

        if(!(event.getPlayer() instanceof Player)){
            return;
        }

        Player player = (Player) event.getPlayer();
        event.setCancelled(true);
        AstroUtil.sendError(player, LangConfig.NO_VILLAGER_TRADING);
    }
}

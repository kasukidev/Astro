package cc.insidious.astro.patch.impl.antiminecart;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;

public class AntiMinecartListener implements Listener {
    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        if(!MainConfig.ANTI_MINECART) return;

        Block block = event.getBlock();
        Player player = event.getPlayer();

        if(block.getType().toString().toLowerCase().contains("minecart")){
            event.setCancelled(true);
            AstroUtil.sendError(player, LangConfig.MINECARTS_DISABLED);
        }
    }

    @EventHandler
    public void onPlace(PlayerInteractEvent event) {
        if (!event.hasItem() || event.getItem().getType() == null || !MainConfig.ANTI_MINECART) {
            return;
        }

        ItemStack block = event.getItem();
        Player player = event.getPlayer();

        if(block.getType().toString().toLowerCase().contains("minecart")){
            event.setCancelled(true);
            AstroUtil.sendError(player, LangConfig.MINECARTS_DISABLED);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPickup(PlayerPickupItemEvent event) {
        ItemStack block = event.getItem().getItemStack();
        Player player = event.getPlayer();

        if(!MainConfig.ANTI_MINECART) return;
        if(block.getType().toString().toLowerCase().contains("minecart")){
            event.setCancelled(true);
            AstroUtil.sendError(player, LangConfig.MINECARTS_DISABLED);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCraft(final CraftItemEvent event) {
        ItemStack block = event.getRecipe().getResult();
        Player player = (Player) event.getWhoClicked();

        if(!MainConfig.ANTI_MINECART) return;
        if(block.getType().toString().toLowerCase().contains("minecart")){
            event.getCurrentItem().setItemMeta(null);
            event.setCancelled(true);
            event.setCurrentItem(null);
            player.updateInventory();
            AstroUtil.sendError(player, LangConfig.MINECARTS_DISABLED);
        }
    }
}

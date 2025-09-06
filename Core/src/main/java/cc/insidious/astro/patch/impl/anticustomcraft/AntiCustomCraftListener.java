package cc.insidious.astro.patch.impl.anticustomcraft;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class AntiCustomCraftListener implements Listener {
    @EventHandler
    public void onCustomItemCraft(CraftItemEvent event){
        if(!MainConfig.ANTI_CUSTOM_MATERIAL_CRAFT) return;

        Player player = (Player) event.getWhoClicked();

        for(ItemStack item : event.getInventory()){
            if(!item.hasItemMeta()) continue;
            ItemMeta meta = item.getItemMeta();
            if(!meta.hasLore()) continue;

            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
            player.updateInventory();
            AstroUtil.sendError(player, LangConfig.NO_CUSTOM_LORE_CRAFTING);
        }
    }
}

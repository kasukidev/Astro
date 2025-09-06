package cc.insidious.astro.patch.impl.antigopple;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;

public class AntiGoppleListener implements Listener {

    @EventHandler
    public void onPlayerEat(PlayerItemConsumeEvent event){
        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();
        XMaterial stackMaterial = XMaterial.matchXMaterial(itemStack);

        if(!MainConfig.ANTI_GOPPLE || !stackMaterial.equals(XMaterial.ENCHANTED_GOLDEN_APPLE)){
            return;
        }

        event.setCancelled(true);
        AstroUtil.sendError(player, LangConfig.GOPPLE_CONSUMING_DISABLED);
    }

    @EventHandler
    public void onGoppleCraft(CraftItemEvent event){
        Player player = (Player) event.getWhoClicked();
        ItemStack result = event.getCurrentItem();
        XMaterial resultType = XMaterial.matchXMaterial(result.getType());

        if(!MainConfig.ANTI_GOPPLE || resultType != XMaterial.ENCHANTED_GOLDEN_APPLE){
            return;
        }

        event.setCancelled(true);
        event.setCurrentItem(null);
        player.updateInventory();
        AstroUtil.sendError(player, LangConfig.GOPPLE_CRAFTING_DISABLED);

    }
}

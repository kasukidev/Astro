package cc.insidious.astro.customitem.listener;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.handler.ICustomItemHandler;
import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.CC;
import com.cryptomorin.xseries.XMaterial;
import de.tr7zw.changeme.nbtapi.NBTItem;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Optional;

public class CustomItemListener implements Listener {
    private final AstroPlugin instance;
    private final ICustomItemHandler customItemHandler;

    public CustomItemListener(AstroPlugin instance) {
        this.instance = instance;
        this.customItemHandler = this.instance.getAstroAPI().get(ICustomItemHandler.class);
    }

    @EventHandler
    public void onBlockPlace(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        ItemStack item = event.getItem();
        if (item == null || item.getType().equals(XMaterial.AIR.parseMaterial())) return;

        this.getCustomItemFromItemStack(item)
                .filter(customItem -> !customItem.isPlaceable())
                .ifPresent(ci -> event.setCancelled(true));
    }


    @EventHandler
    public void onCustomItemCraft(CraftItemEvent event) {
        ItemStack result = event.getRecipe().getResult();
        if (result == null || result.getType().equals(XMaterial.AIR.parseItem())) return;

        NBTItem nbtItem = new NBTItem(result);
        if (!nbtItem.hasTag("customItem")) return;

        event.setCancelled(true);

        if (event.getWhoClicked() instanceof Player) {
            Player player = (Player) event.getWhoClicked();
            AstroUtil.sendError(player, "&cYou may not use custom items in crafting recipes!");
        }
    }

    @EventHandler
    public void onCustomItemDrag(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();

        if (event.getClickedInventory() == null || event.getClickedInventory() != player.getInventory()) return;

        ItemStack cursor = event.getCursor();
        ItemStack target = event.getCurrentItem();
        if (cursor == null || cursor.getType() == XMaterial.AIR.parseMaterial()) return;
        if (target == null || target.getType() == XMaterial.AIR.parseMaterial()) return;

        Optional<AbstractCustomItem> cursorOpt = this.getCustomItemFromItemStack(cursor);
        if (!cursorOpt.isPresent()) return;

        AbstractCustomItem cursorItem = cursorOpt.get();
        if (this.getCustomItemFromItemStack(target)
                .map(targetItem -> targetItem.getCustomItemID().equalsIgnoreCase(cursorItem.getCustomItemID()))
                .orElse(false)) {
            return;
        }

        if(player.getGameMode().equals(GameMode.CREATIVE)){
            AstroUtil.sendError(player, "&cYou may not apply custom items in creative!");
            return;
        }

        cursorItem.onApply(event, player, target);
        event.setCancelled(true);
    }

    @EventHandler
    public void onItemShoot(ProjectileLaunchEvent event) {
        if (!(event.getEntity().getShooter() instanceof Player)) return;

        Player player = (Player) event.getEntity().getShooter();
        ItemStack currentItem = player.getInventory().getItemInHand();
        if (currentItem == null || currentItem.getType().equals(XMaterial.AIR.get())) return;


        NBTItem nbtItem = new NBTItem(currentItem);
        if (!nbtItem.hasTag("customItem")) {
            return;
        }

        AbstractCustomItem customItem = this.getCustomItemFromItemStack(currentItem).orElse(null);

        if (customItem == null) return;

        if (customItem.isThrowable) return;
        player.sendMessage(CC.chat("&c&l(!) &cYou may not throw this custom item!"));
        event.setCancelled(true);
    }

    public Optional<AbstractCustomItem> getCustomItemFromItemStack(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasTag("customItem")) return Optional.empty();

        String customItemID = nbtItem.getString("customItem");
        return this.customItemHandler.getCustomItem(customItemID);
    }
}

package cc.insidious.astro.customitem.menu.items;

import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.CC;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.google.common.collect.Lists;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.AbstractItem;
import xyz.xenondevs.invui.item.impl.SimpleItem;

public class CustomItemDisplayItem extends AbstractItem {
    private final AbstractCustomItem customItem;

    public CustomItemDisplayItem(AbstractCustomItem customItem) {
        this.customItem = customItem;
    }

    @Override
    public ItemProvider getItemProvider() {
        ItemBuilder itemBuilder = new ItemBuilder(customItem.getMaterial())
                .setName(customItem.getDisplayName().replace("%chance%", String.valueOf((int) customItem.getChance())))
                .setLore(customItem.getLore())
                .addLoreLines(Lists.newArrayList("", "&6&lOwner: &f" + customItem.getOwner().getName()));


        return new SimpleItem(itemBuilder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent inventoryClickEvent) {
        if(!player.isOp()) return;
        player.getInventory().addItem(customItem.getItem());
        AstroUtil.sendSuccess(player, "&a&l+1x " + customItem.getDisplayName());
    }
}

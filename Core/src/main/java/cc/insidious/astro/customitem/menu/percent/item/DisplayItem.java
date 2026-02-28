package cc.insidious.astro.customitem.menu.percent.item;

import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.customitem.menu.percent.PercentBuilderMenu;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.item.ItemBuilder;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.AbstractItem;
import xyz.xenondevs.invui.item.impl.SimpleItem;

public class DisplayItem extends AbstractItem {
    private final AbstractCustomItem customItem;
    private final PercentBuilderMenu builderMenu;

    public DisplayItem(AbstractCustomItem customItem, PercentBuilderMenu builderMenu) {
        this.customItem = customItem;
        this.builderMenu = builderMenu;
    }

    @Override
    public ItemProvider getItemProvider() {
        ItemBuilder builder = new ItemBuilder(customItem.getMaterial())
                .setName(customItem.getDisplayName().replace("%chance%", String.valueOf(builderMenu.getCurrentPercent())))
                .setLore(customItem.getLore()
                        .stream()
                        .map(str -> str.replace("%chance%", String.valueOf(builderMenu.getCurrentPercent()))).toList()
                );

        return new SimpleItem(builder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent event) {
        if(!player.isOp()) return;
        this.customItem.setChance(builderMenu.getCurrentPercent());
        player.getInventory().addItem(customItem.getItem());
        player.closeInventory();
        AstroUtil.sendSuccess(player, "&a&l+1x " + customItem.getDisplayName().replace("%chance%", String.valueOf(this.builderMenu.getCurrentPercent())));
    }
}

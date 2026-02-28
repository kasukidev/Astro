package cc.insidious.astro.customitem.menu.percent.item;

import cc.insidious.astro.customitem.menu.percent.PercentBuilderMenu;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.AbstractItem;
import xyz.xenondevs.invui.item.impl.SimpleItem;

public class ChangeItem extends AbstractItem {
    private final int incrementAmount;
    public final PercentBuilderMenu builderMenu;
    String type;

    public ChangeItem(int incrementAmount, PercentBuilderMenu builderMenu) {
        this.incrementAmount = incrementAmount;
        this.builderMenu = builderMenu;
        this.type = (incrementAmount > 0) ? "add" : "subtract";
    }

    @Override
    public ItemProvider getItemProvider() {
        boolean isAdding = incrementAmount > 0;
        String displayName = isAdding ? "&a&lAdd " + incrementAmount + "%" : "&c&lSubtract " + Math.abs(incrementAmount) + "%";
        XMaterial materialType = isAdding ? XMaterial.LIME_STAINED_GLASS_PANE : XMaterial.RED_STAINED_GLASS_PANE;

        ItemBuilder builder = new ItemBuilder(materialType)
                .setName(displayName)
                .setLore(Lists.newArrayList(
                        "&7Click to " + type + " " + Math.abs(incrementAmount) + "% to this",
                        "&7custom item."
                ));

        return new SimpleItem(builder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent event) {
        this.builderMenu.updatePercentage(incrementAmount);
        this.builderMenu.openMenu(player);
        AstroUtil.sendSuccess(player, "&a" + this.capitalize(type) + "ing " + Math.abs(incrementAmount) + "% to this custom item!");
    }

    public String capitalize(String word) {
        if (word == null || word.isEmpty()) return word;

        return Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
    }
}

package cc.insidious.astro.patch.menu.items;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;
import xyz.xenondevs.invui.gui.PagedGui;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.AbstractItem;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.item.impl.controlitem.ControlItem;

public class CurrentPageItem extends ControlItem<PagedGui<?>> {
    @Override
    public ItemProvider getItemProvider(PagedGui<?> gui) {
        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.FEATHER)
                .setName("&7&lPage " + (gui.getCurrentPage() + 1) + " of " + gui.getPageAmount())
                .setLore(Lists.newArrayList(
                        "&7You are currently viewing",
                        "&7page " + (gui.getCurrentPage() + 1)
                ));


        return new SimpleItem(itemBuilder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent event) {

    }
}

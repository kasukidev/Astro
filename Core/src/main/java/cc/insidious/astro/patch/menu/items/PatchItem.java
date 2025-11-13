package cc.insidious.astro.patch.menu.items;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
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

public class PatchItem extends AbstractItem {
    private final AbstractPatch patch;

    public PatchItem(AbstractPatch patch) {
        this.patch = patch;
    }

    @Override
    public ItemProvider getItemProvider() {
        ItemBuilder builder = new ItemBuilder(XMaterial.EMERALD)
                .setName("&a&l" + patch.getPatchId())
                .setLore(Lists.newArrayList(
                        "&6&l* &eInternal: &f" + patch.getPatchId(),
                        "&6&l* &eOwner: " + patch.getOwner().getName()
                ));

        return new SimpleItem(builder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent event) {

    }
}

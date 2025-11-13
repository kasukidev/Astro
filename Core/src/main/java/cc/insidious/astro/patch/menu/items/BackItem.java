package cc.insidious.astro.patch.menu.items;

import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import xyz.xenondevs.invui.gui.PagedGui;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.item.impl.controlitem.PageItem;

public class BackItem extends PageItem {
    public BackItem() {
        super(false);
    }

    @Override
    public ItemProvider getItemProvider(PagedGui<?> gui) {
        ItemBuilder builder = new ItemBuilder(XMaterial.ARROW)
                .setName("&a&lPrevious Page")
                .addLoreLines(Lists.newArrayList(
                        gui.hasPreviousPage() ? "&7Go to page &a" + gui.getCurrentPage() + "&7/&a " + gui.getPageAmount()
                                : "&7You can't go futher back!"
                ));

        return new SimpleItem(builder.build()).getItemProvider();
    }
}

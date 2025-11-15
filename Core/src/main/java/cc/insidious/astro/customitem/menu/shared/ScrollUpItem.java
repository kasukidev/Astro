package cc.insidious.astro.customitem.menu.shared;

import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import xyz.xenondevs.invui.gui.ScrollGui;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.item.impl.controlitem.ScrollItem;

public class ScrollUpItem extends ScrollItem {
    public ScrollUpItem() {
        super(-1);
    }

    @Override
    public ItemProvider getItemProvider(ScrollGui<?> scrollGui) {
        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.LIME_STAINED_GLASS_PANE)
                .setName("&a&lScroll Up &7(Click)");

        if (!scrollGui.canScroll(-1))
            itemBuilder.setType(XMaterial.BARRIER.parseMaterial());
            itemBuilder.addLoreLines(Lists.newArrayList("&7You may not scroll further up"));

        return new SimpleItem(itemBuilder.build()).getItemProvider();
    }
}

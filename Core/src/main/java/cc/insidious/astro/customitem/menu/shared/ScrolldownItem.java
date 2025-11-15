package cc.insidious.astro.customitem.menu.shared;

import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import xyz.xenondevs.invui.gui.ScrollGui;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.item.impl.controlitem.ScrollItem;

public class ScrolldownItem extends ScrollItem {
    public ScrolldownItem() {
        super(1);
    }

    @Override
    public ItemProvider getItemProvider(ScrollGui<?> scrollGui) {
        ItemBuilder builder = new ItemBuilder(XMaterial.RED_STAINED_GLASS_PANE)
                .setName("&a&lScroll Down &7(Click)");

        if (!scrollGui.canScroll(1))
            builder.setType(XMaterial.BARRIER.parseMaterial());
            builder.addLoreLines(Lists.newArrayList("&7You may not scroll further down!"));

        return new SimpleItem(builder.build()).getItemProvider();
    }
}

package cc.insidious.astro.customitem.menu.customitem;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.handler.ICustomItemHandler;
import cc.insidious.astro.customitem.menu.customitem.items.CustomItemDisplayItem;
import cc.insidious.astro.customitem.menu.shared.ScrollUpItem;
import cc.insidious.astro.customitem.menu.shared.ScrolldownItem;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.entity.Player;
import xyz.xenondevs.invui.gui.Gui;
import xyz.xenondevs.invui.gui.ScrollGui;
import xyz.xenondevs.invui.gui.structure.Markers;
import xyz.xenondevs.invui.item.Item;
import xyz.xenondevs.invui.item.builder.ItemBuilder;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.window.Window;

import java.util.List;
import java.util.stream.Collectors;

public class CustomItemMenu  {
    private final AstroPlugin instance;
    private final ICustomItemHandler customItemHandler;

    public CustomItemMenu(AstroPlugin instance) {
        this.instance = instance;
        this.customItemHandler = this.instance.getAstroAPI().get(ICustomItemHandler.class);
    }

    public void openMenu(Player player){
        Item border = new SimpleItem(new ItemBuilder(XMaterial.BLACK_STAINED_GLASS_PANE.parseItem()).setDisplayName(""));
        List<Item> items = customItemHandler.getAllCustomItems().stream()
                .map(item -> new CustomItemDisplayItem(item, this.instance))
                .collect(Collectors.toList());

        Gui gui = ScrollGui.items()
                .setStructure(
                        "x x x x x x x x u",
                        "x x x x x x x x #",
                        "x x x x x x x x #",
                        "x x x x x x x x #",
                        "x x x x x x x x #",
                        "x x x x x x x x d")
                .addIngredient('x', Markers.CONTENT_LIST_SLOT_HORIZONTAL)
                .addIngredient('#', border)
                .addIngredient('u', new ScrollUpItem())
                .addIngredient('d', new ScrolldownItem())
                .setContent(items)
                .build();

        Window window = Window.single()
                .setViewer(player)
                .setTitle("Custom Items")
                .setGui(gui).build();

        window.open();
    }
}

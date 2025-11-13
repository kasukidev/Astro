package cc.insidious.astro.patch.menu;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.patch.handler.IPatchHandler;
import cc.insidious.astro.patch.menu.items.BackItem;
import cc.insidious.astro.patch.menu.items.CurrentPageItem;
import cc.insidious.astro.patch.menu.items.FowardItem;
import cc.insidious.astro.patch.menu.items.PatchItem;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.entity.Player;
import xyz.xenondevs.invui.gui.Gui;
import xyz.xenondevs.invui.gui.PagedGui;
import xyz.xenondevs.invui.gui.structure.Markers;
import xyz.xenondevs.invui.item.Item;
import xyz.xenondevs.invui.item.impl.SimpleItem;
import xyz.xenondevs.invui.window.Window;

import java.util.List;
import java.util.stream.Collectors;

public class PatchMenu {
    private final AstroPlugin instance;
    private final IPatchHandler patchHandler;

    public PatchMenu(AstroPlugin instance) {
        this.instance = instance;
        this.patchHandler = this.instance.getAstroAPI().get(IPatchHandler.class);
    }

    public void openMenu(Player player){
        Item border = new SimpleItem(new ItemBuilder(XMaterial.GRAY_STAINED_GLASS_PANE)
                .setName("&7")
                .build());

        List<Item> items = patchHandler.getAllPatches()
                .stream()
                .map(PatchItem::new)
                .collect(Collectors.toList());

        Gui gui = PagedGui.items().setStructure(
                "x x x x x x x x x",
                "# # # < + > # # #")
                .addIngredient('x', Markers.CONTENT_LIST_SLOT_HORIZONTAL)
                .addIngredient('#', border)
                .addIngredient('>', new FowardItem())
                .addIngredient('<', new BackItem())
                .addIngredient('+', new CurrentPageItem())
                .setContent(items)
                .build();

        Window window = Window.single()
                .setViewer(player)
                .setTitle("Active Patches")
                .setGui(gui)
                .build();

        window.open();
    }
}

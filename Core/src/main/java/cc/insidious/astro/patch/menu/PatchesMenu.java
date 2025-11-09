package cc.insidious.astro.patch.menu;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.patch.handler.IPatchHandler;
import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import com.sun.tools.javac.util.List;
import org.bukkit.entity.Player;

public class PatchesMenu {
    private final AstroPlugin instance;
    private final IPatchHandler patchHandler;

    public PatchesMenu(AstroPlugin instance) {
        this.instance = instance;
        this.patchHandler = this.instance.getAstroAPI().get(IPatchHandler.class);
    }

    public void openMenu(Player player){
        SGMenu menu = this.instance.getSpiGUI().create("Active Patches", 1);
        menu.setAutomaticPaginationEnabled(true);

        this.patchHandler.getAllPatches().forEach(
                patch -> menu.addButton(this.getPatchDisplayButton(patch)));

        player.openInventory(menu.getInventory());
    }

    private SGButton getPatchDisplayButton(AbstractPatch patch){
        return new SGButton(new ItemBuilder(XMaterial.EMERALD.parseItem())
                .name("&6&l" + patch.getPatchId().toUpperCase())
                .lore(Lists.newArrayList(
                        "&6&l* &eInternal: &f" + patch.getPatchId(),
                        "&6&l* &eOwning Plugin: &f" + patch.getOwner()
                ))
                .build());
    }
}

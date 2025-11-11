package cc.insidious.astro.customitem.menu;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.handler.ICustomItemHandler;
import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class CustomItemMenu {
    private final AstroPlugin instance;
    private final ICustomItemHandler customItemHandler;

    public CustomItemMenu(AstroPlugin instance) {
        this.instance = instance;
        this.customItemHandler = this.instance.getAstroAPI().get(ICustomItemHandler.class);
    }

    public void openMenu(Player player){
        SGMenu menu = this.instance.getSpiGUI().create("Custom Items", 5);
        menu.setAutomaticPaginationEnabled(true);
        this.customItemHandler.getAllCustomItems().forEach(item -> menu.addButton(this.getCustomItemDisplay(item)));
        player.openInventory(menu.getInventory());
    }

    private SGButton getCustomItemDisplay(AbstractCustomItem customItem){
        List<String> lore = new ArrayList<>(customItem.getLore());
        lore.add("");
        lore.add("&6&lOwner: &e" + customItem.getOwner().getName());

        return new SGButton(new ItemBuilder(customItem.getMaterial().parseItem())
                .name(customItem.getDisplayName().replace("%chance%", "100"))
                .lore(lore)
                .build()).withListener(event -> {
            Player player = (Player) event.getWhoClicked();
            if(!player.isOp()) return;

            player.getInventory().addItem(customItem.getItem());
        });
    }
}

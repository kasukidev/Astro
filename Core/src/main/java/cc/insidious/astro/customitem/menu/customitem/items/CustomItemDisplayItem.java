package cc.insidious.astro.customitem.menu.customitem.items;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.customitem.menu.percent.PercentBuilderMenu;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;
import xyz.xenondevs.invui.item.ItemProvider;
import xyz.xenondevs.invui.item.impl.AbstractItem;
import xyz.xenondevs.invui.item.impl.SimpleItem;

import java.util.stream.Collectors;

public class CustomItemDisplayItem extends AbstractItem {
    private final AbstractCustomItem customItem;
    private final AstroPlugin instance;

    public CustomItemDisplayItem(AbstractCustomItem customItem, AstroPlugin instance) {
        this.customItem = customItem;
        this.instance = instance;
    }

    @Override
    public ItemProvider getItemProvider() {
        ItemBuilder itemBuilder = new ItemBuilder(customItem.getMaterial())
                .setName(customItem.getDisplayName().replace("%chance%", "100"))
                .setLore(customItem.getLore().stream().map(str -> str.replace("%chance%", "100")).collect(Collectors.toList()))
                .addLoreLines(Lists.newArrayList("", "&6&lOwner: &f" + customItem.getOwner().getName()));

        if(customItem.getCustomItemID().equalsIgnoreCase("ARMOR_CRYSTAL")){
            itemBuilder.addLoreLines(Lists.newArrayList("&6&lAlternative Command: &f/armory crystalbuilder"));
        }


        return new SimpleItem(itemBuilder.build()).getItemProvider();
    }

    @Override
    public void handleClick(@NotNull ClickType clickType, @NotNull Player player, @NotNull InventoryClickEvent inventoryClickEvent) {
        if(!player.isOp()) return;
        if(customItem.isUseChance()){
            PercentBuilderMenu builderMenu = new PercentBuilderMenu(this.instance, this.customItem);
            builderMenu.openMenu(player);
            player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 1.2f);
            return;
        }

        player.getInventory().addItem(customItem.getItem());
        AstroUtil.sendSuccess(player, "&a&l+1x " + customItem.getDisplayName());
    }
}

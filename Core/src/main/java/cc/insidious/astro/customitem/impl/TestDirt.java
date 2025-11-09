package cc.insidious.astro.customitem.impl;

import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.utilities.item.ItemBuilder;
import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class TestDirt extends AbstractCustomItem {
    public TestDirt(JavaPlugin owner) {
        super(owner, "COOL_DIRT");
    }

    @Override
    public String getDisplayName() {
        return "&6&lDope Ass Dirt";
    }

    @Override
    public List<String> getLore() {
        return Lists.newArrayList(
                "&7Still worth more than Demonic"
        );
    }

    @Override
    public XMaterial getMaterial() {
        return XMaterial.DIRT;
    }

    @Override
    public ItemStack getItem() {
        return new ItemBuilder(this.getMaterial())
                .setName(this.getDisplayName())
                .setLore(this.getLore())
                .buildWithNBT(this.getCustomItemID());
    }

    @Override
    public boolean isCraftable() {
        return false;
    }

    @Override
    public boolean isPlaceable() {
        return false;
    }

    @Override
    public boolean isApplicable() {
        return true;
    }

    @Override
    public void onApply(InventoryClickEvent event, Player player, ItemStack appliedTo){
        Bukkit.getLogger().info("[CustomItems] Applying " + this.getCustomItemID() + " to " + appliedTo.getType().name());
        event.setCancelled(true);
    }
}

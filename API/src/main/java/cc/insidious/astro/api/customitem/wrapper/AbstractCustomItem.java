package cc.insidious.astro.api.customitem.wrapper;

import com.cryptomorin.xseries.XMaterial;
import de.tr7zw.changeme.nbtapi.NBTItem;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

@Getter
public abstract class AbstractCustomItem {

    private final JavaPlugin owner;
    private final String customItemID;

    @Setter
    public double chance = 100;

    public AbstractCustomItem(JavaPlugin owner, String customItemID) {
        this.owner = owner;
        this.customItemID = customItemID;
    }

    public abstract String getDisplayName();
    public abstract List<String> getLore();
    public abstract XMaterial getMaterial();
    public abstract ItemStack getItem();
    public boolean isCraftable = false;
    public boolean isPlaceable = false;
    public boolean isApplicable = false;
    public boolean isThrowable = false;
    public boolean useChance = false;

    public void onApply(InventoryClickEvent event, Player player, ItemStack appliedTo) {

    }

    public void removeFromCursor(InventoryClickEvent event) {
        ItemStack cursor = event.getCursor();
        if(cursor.getAmount() <= 1){
            Player player = (Player) event.getWhoClicked();
            player.setItemOnCursor(null);
            return;
        }

        cursor.setAmount(cursor.getAmount() - 1);
    }

    public boolean rollChance(ItemStack itemStack) {
        double rollChance = this.getChance(itemStack);
        if (rollChance <= 0) return false;
        if (rollChance >= 100) return true;

        return Math.random() * 100 <= rollChance;
    }

    public double getChance(ItemStack item) {
        if (item == null) return this.chance;
        NBTItem nbt = new NBTItem(item);
        return nbt.hasTag("applyChance") ? nbt.getDouble("applyChance") : this.chance;
    }
}

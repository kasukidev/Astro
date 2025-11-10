package cc.insidious.astro.api.customitem.wrapper;

import com.cryptomorin.xseries.XMaterial;
import lombok.Getter;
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

    public AbstractCustomItem(JavaPlugin owner, String customItemID) {
        this.owner = owner;
        this.customItemID = customItemID;
    }

    public abstract String getDisplayName();
    public abstract List<String> getLore();
    public abstract XMaterial getMaterial();
    public abstract ItemStack getItem();
    public abstract boolean isCraftable();
    public abstract boolean isPlaceable();
    public abstract boolean isApplicable();

    public void onApply(InventoryClickEvent event, Player player, ItemStack appliedTo) {

    }

    public void removeFromCursor(InventoryClickEvent event) {
        ItemStack cursor = event.getCursor();
        if(cursor.getAmount() <= 1){
            event.setCurrentItem(null);
            return;
        }

        cursor.setAmount(cursor.getAmount() - 1);
    }
}

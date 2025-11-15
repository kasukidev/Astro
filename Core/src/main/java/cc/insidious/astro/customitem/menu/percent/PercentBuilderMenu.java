package cc.insidious.astro.customitem.menu.percent;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.customitem.menu.percent.item.DisplayItem;
import cc.insidious.astro.customitem.menu.percent.item.ChangeItem;
import lombok.Getter;
import org.bukkit.entity.Player;
import xyz.xenondevs.invui.gui.Gui;
import xyz.xenondevs.invui.window.Window;

@Getter
public class PercentBuilderMenu {
    private final AstroPlugin instance;
    private final AbstractCustomItem customItem;
    int currentPercent = 0;

    public PercentBuilderMenu(AstroPlugin instance, AbstractCustomItem customItem) {
        this.instance = instance;
        this.customItem = customItem;
    }

    public void openMenu(Player player){
        Gui gui = Gui.normal().setStructure(
                "a b c d e f g h i")
                .addIngredient('a', new ChangeItem(1, this))
                .addIngredient('b', new ChangeItem(5, this))
                .addIngredient('c', new ChangeItem(10, this))
                .addIngredient('d', new ChangeItem(25, this))
                .addIngredient('e', new DisplayItem(this.customItem, this))
                .addIngredient('f', new ChangeItem(-25, this))
                .addIngredient('g', new ChangeItem(-10, this))
                .addIngredient('h', new ChangeItem(-5, this))
                .addIngredient('i', new ChangeItem(-1, this))
                .build();

        Window window = Window.single()
                .setTitle("Percentage Builder")
                .setViewer(player)
                .setGui(gui)
                .build();

        window.open();
    }

    public void updatePercentage(int amount) {
        this.currentPercent = Math.max(0, Math.min(100, currentPercent + amount));
    }
}

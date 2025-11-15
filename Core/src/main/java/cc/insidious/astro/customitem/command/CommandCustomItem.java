package cc.insidious.astro.customitem.command;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.customitem.menu.customitem.CustomItemMenu;
import cc.insidious.fethmusmioma.annotation.Command;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

public class CommandCustomItem {
    private final AstroPlugin instance;

    public CommandCustomItem(AstroPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "customitem", aliases = {"customitems"}, permission = "astro.customitem")
    public void executeCustomItem(Player player){
        CustomItemMenu customItemMenuNew = new CustomItemMenu(instance);
        customItemMenuNew.openMenu(player);

        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 1.2f);
    }
}

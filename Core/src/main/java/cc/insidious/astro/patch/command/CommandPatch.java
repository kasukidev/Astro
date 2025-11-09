package cc.insidious.astro.patch.command;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.patch.menu.PatchesMenu;
import cc.insidious.fethmusmioma.annotation.Command;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

public class CommandPatch {
    private final AstroPlugin instance;

    public CommandPatch(AstroPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "patch", aliases = {"patches"}, permission = "astro.patch")
    public void executePatch(Player player){
        PatchesMenu patchesMenu = new PatchesMenu(this.instance);
        patchesMenu.openMenu(player);
        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 1.2f);
    }
}

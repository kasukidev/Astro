package cc.insidious.astro.patch.impl.enderpearlcooldown;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.utilities.cooldown.Cooldown;
import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class EnderpearlCooldownPatch extends AbstractPatch {

    private EnderpearlCooldownListener enderpearlCooldownListener;
    public EnderpearlCooldownPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ENDERPEARL_COOLDOWN){
            return;
        }

        this.enderpearlCooldownListener = new EnderpearlCooldownListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.enderpearlCooldownListener, owner);
    }

    @Override
    public void unregister() {
        if (this.enderpearlCooldownListener != null) {
            HandlerList.unregisterAll(this.enderpearlCooldownListener);
        }
    }
}

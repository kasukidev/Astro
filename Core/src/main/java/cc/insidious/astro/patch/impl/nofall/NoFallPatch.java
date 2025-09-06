package cc.insidious.astro.patch.impl.nofall;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class NoFallPatch extends AbstractPatch {

    private NoFallListener noFallListener;
    public NoFallPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.NO_FALL_DAMAGE){
            return;
        }

        this.noFallListener = new NoFallListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.noFallListener, owner);
    }

    @Override
    public void unregister() {
        if (this.noFallListener != null) {
            HandlerList.unregisterAll(this.noFallListener);
        }
    }
}

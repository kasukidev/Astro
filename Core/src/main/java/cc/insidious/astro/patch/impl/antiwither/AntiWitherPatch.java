package cc.insidious.astro.patch.impl.antiwither;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AntiWitherPatch extends AbstractPatch {

    private AntiWitherListener antiWitherListener;
    public AntiWitherPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ANTI_WITHER){
            return;
        }

        this.antiWitherListener = new AntiWitherListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.antiWitherListener, owner);
    }

    @Override
    public void unregister() {
        if (this.antiWitherListener != null) {
            HandlerList.unregisterAll(this.antiWitherListener);
        }
    }
}

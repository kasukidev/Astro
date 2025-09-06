package cc.insidious.astro.patch.impl.autorespawn;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AutoRespawnPatch extends AbstractPatch {

    private AutoRespawnListener autoRespawnListener;
    public AutoRespawnPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.AUTO_RESPAWN){
            return;
        }

        JavaPlugin owner = this.getOwner();
        this.autoRespawnListener = new AutoRespawnListener(owner);
        owner.getServer().getPluginManager().registerEvents(this.autoRespawnListener, owner);
    }

    @Override
    public void unregister() {
        if (this.autoRespawnListener != null) {
            HandlerList.unregisterAll(this.autoRespawnListener);
        }
    }
}

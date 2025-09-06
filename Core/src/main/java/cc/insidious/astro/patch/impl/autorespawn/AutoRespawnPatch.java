package cc.insidious.astro.patch.impl.autorespawn;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AutoRespawnPatch extends AbstractPatch {

    private AutoRespawnListener autoRespawnListener;
    public AutoRespawnPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        this.autoRespawnListener = new AutoRespawnListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.autoRespawnListener, owner);
    }

    @Override
    public void unregister() {
        if (this.autoRespawnListener != null) {
            HandlerList.unregisterAll(this.autoRespawnListener);
        }
    }
}

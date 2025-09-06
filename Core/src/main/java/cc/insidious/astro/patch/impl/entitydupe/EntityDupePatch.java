package cc.insidious.astro.patch.impl.entitydupe;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class EntityDupePatch extends AbstractPatch {

    private EntityDupeListener antiPortalListener;
    public EntityDupePatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ENTITY_DUPE_PATCHES){
            return;
        }

        this.antiPortalListener = new EntityDupeListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.antiPortalListener, owner);
    }

    @Override
    public void unregister() {
        if (this.antiPortalListener != null) {
            HandlerList.unregisterAll(this.antiPortalListener);
        }
    }
}

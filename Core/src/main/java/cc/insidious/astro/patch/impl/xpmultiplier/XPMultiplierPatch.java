package cc.insidious.astro.patch.impl.xpmultiplier;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class XPMultiplierPatch extends AbstractPatch {

    private XPMultiplierListener xpMultiplierListener;
    public XPMultiplierPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.EXP_MULTIPLIER){
            return;
        }

        JavaPlugin owner = this.getOwner();
        this.xpMultiplierListener = new XPMultiplierListener();
        owner.getServer().getPluginManager().registerEvents(this.xpMultiplierListener, owner);
    }

    @Override
    public void unregister() {
        if (this.xpMultiplierListener != null) {
            HandlerList.unregisterAll(this.xpMultiplierListener);
        }
    }
}

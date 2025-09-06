package cc.insidious.astro.patch.impl.antigopple;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AntiGopplePatch extends AbstractPatch {

    private AntiGoppleListener antiGoppleListener;
    public AntiGopplePatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ANTI_GOPPLE){
            return;
        }

        this.antiGoppleListener = new AntiGoppleListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.antiGoppleListener, owner);
    }

    @Override
    public void unregister() {
        if (this.antiGoppleListener != null) {
            HandlerList.unregisterAll(this.antiGoppleListener);
        }
    }
}

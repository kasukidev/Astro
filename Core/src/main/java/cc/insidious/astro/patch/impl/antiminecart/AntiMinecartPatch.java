package cc.insidious.astro.patch.impl.antiminecart;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AntiMinecartPatch extends AbstractPatch {

    private AntiMinecartListener antiMinecartListener;
    public AntiMinecartPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ANTI_MINECART){
            return;
        }

        this.antiMinecartListener = new AntiMinecartListener();
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.antiMinecartListener, owner);
    }

    @Override
    public void unregister() {
        if (this.antiMinecartListener != null) {
            HandlerList.unregisterAll(this.antiMinecartListener);
        }
    }
}

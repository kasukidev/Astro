package cc.insidious.astro.patch.impl.antiboat;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AntiBoatPatch extends AbstractPatch {

    private AntiBoatListener antiBoatListener;
    public AntiBoatPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ANTI_BOAT){
            return;
        }

        JavaPlugin owner = this.getOwner();
        this.antiBoatListener = new AntiBoatListener();
        owner.getServer().getPluginManager().registerEvents(this.antiBoatListener, owner);
    }

    @Override
    public void unregister() {
        if (this.antiBoatListener != null) {
            HandlerList.unregisterAll(this.antiBoatListener);
        }
    }
}

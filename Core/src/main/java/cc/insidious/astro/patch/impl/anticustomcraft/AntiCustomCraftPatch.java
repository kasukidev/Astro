package cc.insidious.astro.patch.impl.anticustomcraft;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AntiCustomCraftPatch extends AbstractPatch {

    private AntiCustomCraftListener antiGoppleListener;
    public AntiCustomCraftPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        if(!MainConfig.ANTI_CUSTOM_MATERIAL_CRAFT){
            return;
        }

        this.antiGoppleListener = new AntiCustomCraftListener();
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

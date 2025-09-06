package cc.insidious.astro.patch.impl.deathxp;

import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.atlas.api.AtlasAPI;
import cc.insidious.atlas.api.bottle.IBottleHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class DeathXPPatch extends AbstractPatch {

    private DeathXPListener deathXPListener;
    public DeathXPPatch(JavaPlugin owner, String patchId) {
        super(owner, patchId);
    }

    @Override
    public void register() {
        AtlasAPI atlasAPI = AtlasAPI.getInstance();

        if(!MainConfig.EXP_BOTTLE_ON_DEATH || atlasAPI == null || atlasAPI.get(IBottleHandler.class) == null){
            return;
        }

        this.deathXPListener = new DeathXPListener(atlasAPI.get(IBottleHandler.class));
        JavaPlugin owner = this.getOwner();
        owner.getServer().getPluginManager().registerEvents(this.deathXPListener, owner);
    }

    @Override
    public void unregister() {
        if (this.deathXPListener != null) {
            HandlerList.unregisterAll(this.deathXPListener);
        }
    }
}

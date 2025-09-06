package cc.insidious.astro.patch.impl.antiwither;

import cc.insidious.astro.config.MainConfig;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Skeleton.SkeletonType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class AntiWitherListener implements Listener {

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if(!MainConfig.ANTI_MINECART) return;
        if (!(event.getEntity() instanceof Skeleton)) return;

        Skeleton skeleton = (Skeleton) event.getEntity();

        if (skeleton.getSkeletonType() == SkeletonType.WITHER) {
            event.getDrops().removeIf(drop -> {
                XMaterial material = XMaterial.matchXMaterial(drop);
                return material == XMaterial.WITHER_SKELETON_SKULL;
            });
        }
    }
}


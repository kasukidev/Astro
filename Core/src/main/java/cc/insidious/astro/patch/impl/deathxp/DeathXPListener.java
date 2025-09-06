package cc.insidious.astro.patch.impl.deathxp;

import cc.insidious.astro.utilities.exp.ExperienceUtil;
import cc.insidious.atlas.api.bottle.IBottleHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathXPListener implements Listener {
    private final IBottleHandler bottleHandler;

    public DeathXPListener(IBottleHandler bottleHandler) {
        this.bottleHandler = bottleHandler;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerDeath(PlayerDeathEvent event){
        if(event.getEntity() == null){
            return;
        }

        Player player = event.getEntity();
        int totalEXP = ExperienceUtil.getTotalExperience(player);

        if(totalEXP <= 0){
            return;
        }

        event.setDroppedExp(0);
        event.getDrops().add(bottleHandler.getBottleItem(player.getName(), totalEXP));
    }
}

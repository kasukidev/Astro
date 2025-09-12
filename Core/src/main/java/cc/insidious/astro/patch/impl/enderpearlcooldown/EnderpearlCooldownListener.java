package cc.insidious.astro.patch.impl.enderpearlcooldown;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import cc.insidious.astro.util.AstroUtil;
import cc.insidious.astro.utilities.cooldown.Cooldown;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.Bukkit;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class EnderpearlCooldownListener implements Listener {

    private Cooldown cooldown;

    public EnderpearlCooldownListener() {
        this.cooldown = new Cooldown();
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if(!isThrowingEnderPearl(event)) {
            return;
        }

        Player player = event.getPlayer();

        if(!this.cooldown.isActive(player.getUniqueId())) {
            return;
        }

        long timeLeft = (int) Math.ceil(this.cooldown.getRemaining(player.getUniqueId()) / 1000.0);
        event.setCancelled(true);
        event.setUseItemInHand(Event.Result.DENY);
        AstroUtil.sendPrefix(player, LangConfig.ENDERPEARL_COOLDOWN_ACTIVE.replace("%time%", String.valueOf(timeLeft)));
        player.updateInventory();
    }

    @EventHandler
    public void onPlayerTeleport(PlayerTeleportEvent event){
        Player player = event.getPlayer();

        if(event.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL && !event.isCancelled() && !player.hasPermission("astro.enderpearl_cooldown_bypass")) {
            return;
        }

        if(this.cooldown.isActive(player.getUniqueId())) {
            long timeLeft = (int) Math.ceil(this.cooldown.getRemaining(player.getUniqueId()) / 1000.0);
            AstroUtil.sendPrefix(player, LangConfig.ENDERPEARL_COOLDOWN_ACTIVE.replace("%time%", String.valueOf(timeLeft)));
            event.setCancelled(true);
            return;
        }

        this.cooldown.placeOnCooldown(player.getUniqueId(), MainConfig.ENDERPEARL_COOLDOWN_MS);
    }

    private boolean isThrowingEnderPearl(PlayerInteractEvent event) {
        if(!event.getAction().equals(Action.RIGHT_CLICK_AIR) && !event.getAction().equals(Action.RIGHT_CLICK_BLOCK)) {
            return false;
        }
        if(!event.hasItem()) {
            return false;
        }

        XMaterial itemType = XMaterial.matchXMaterial(event.getItem());
        boolean isPearl = itemType.equals(XMaterial.ENDER_PEARL);
        return isPearl;
    }
}

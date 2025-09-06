package cc.insidious.astro.util;

import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.utilities.CC;
import com.cryptomorin.xseries.XSound;
import lombok.experimental.UtilityClass;
import org.bukkit.entity.Player;

@UtilityClass
public class AstroUtil {
    public void sendSuccess(Player player, String message){
        sendPrefix(player, message);
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

    public void sendError(Player player, String message){
        sendPrefix(player, message);
        player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
    }

    public void sendPrefix(Player player, String message){
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " " + message));
    }
}

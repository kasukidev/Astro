package cc.insidious.astro.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class LangConfig extends Config {
    @ConfigAnnotation(path = "prefix")
    public static String SERVER_PREFIX = "&8[&b&lRavage&d&lPvP&8]";

    @ConfigAnnotation(path = "gopple_consuming_disabled")
    public static String GOPPLE_CONSUMING_DISABLED = "&cYou &ncannot&c consume enchanted golden apples!";

    @ConfigAnnotation(path = "goppple_crafting_disabled")
    public static String GOPPLE_CRAFTING_DISABLED = "&cYou &ncannot&c consume enchanted golden apples!";

    @ConfigAnnotation(path = "no_custom_lore_crafting")
    public static String NO_CUSTOM_LORE_CRAFTING = "&cYou &ncannot&c craft using materials that have custom lore.";

    @ConfigAnnotation(path = "no_mounting")
    public static String NO_MOUNTING = "&cYou &ncannot&c mount mobs.";

    @ConfigAnnotation(path = "no_mounting")
    public static String NO_OPENING_HORSE_CHEST = "&cYou &ncannot&c open chests on a horse.";

    @ConfigAnnotation(path = "no_mounting")
    public static String NO_VILLAGER_TRADING = "&cYou &ncannot&c trade with villagers.";

    @ConfigAnnotation(path = "no_invis_potions")
    public static String NO_INVIS_POTIONS = "&cYou &ncannot&c brew or use invisibility potions.";

    @ConfigAnnotation(path = "minecarts_disabled")
    public static String MINECARTS_DISABLED = "&cYou &ncannot&c use or place minecarts.";


    public LangConfig(JavaPlugin plugin) {
        super(plugin, "lang");
    }
}

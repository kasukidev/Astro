package cc.insidious.astro.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class MainConfig extends Config {

    @ConfigAnnotation(path = "anti_boat")
    public static boolean ANTI_BOAT = true;

    @ConfigAnnotation(path = "anti_custom_material_craft")
    public static boolean ANTI_CUSTOM_MATERIAL_CRAFT = true;

    @ConfigAnnotation(path = "anti_gopple")
    public static boolean ANTI_GOPPLE = true;

    @ConfigAnnotation(path = "anti_wither")
    public static boolean ANTI_WITHER = true;

    @ConfigAnnotation(path = "anti_minecart")
    public static boolean ANTI_MINECART = true;

    @ConfigAnnotation(path = "auto_respawn")
    public static boolean AUTO_RESPAWN = true;

    @ConfigAnnotation(path = "auto_respawn_delay_ms")
    public static long AUTO_RESPAWN_DELAY = 100L;

    @ConfigAnnotation(path = "entity_dupe_patches")
    public static boolean ENTITY_DUPE_PATCHES = true;

    @ConfigAnnotation(path = "exp_bottle_on_death")
    public static boolean EXP_BOTTLE_ON_DEATH = true;

    @ConfigAnnotation(path = "exp_multiplier")
    public static boolean EXP_MULTIPLIER = true;

    @ConfigAnnotation(path = "exp_multiplier_amount")
    public static int EXP_MULTIPLIER_AMOUNT = 2;

    @ConfigAnnotation(path = "enderpearl_cooldown")
    public static boolean ENDERPEARL_COOLDOWN = true;

    @ConfigAnnotation(path = "enderpearl_cooldown_duration_ms")
    public static long ENDERPEARL_COOLDOWN_MS = 10000;

    @ConfigAnnotation(path = "no_fall_damage")
    public static boolean NO_FALL_DAMAGE = false;
    
    public MainConfig(JavaPlugin plugin) {
        super(plugin, "config");
    }
}

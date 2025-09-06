package cc.insidious.astro.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class MainConfig extends Config {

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

    @ConfigAnnotation(path = "entity_dupe_patches")
    public static boolean ENTITY_DUPE_PATCHES = true;

    @ConfigAnnotation(path = "no_fall_damage")
    public static boolean NO_FALL_DAMAGE = false;

    public MainConfig(JavaPlugin plugin) {
        super(plugin, "config");
    }
}

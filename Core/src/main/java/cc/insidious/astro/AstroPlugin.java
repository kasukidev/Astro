package cc.insidious.astro;

import cc.insidious.astro.api.AstroAPI;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.astro.registration.data.ConfigRegistrationHandler;
import cc.insidious.astro.registration.data.ModuleRegistrationHandler;
import cc.insidious.astro.registration.gameplay.CommandRegistrationHandler;
import cc.insidious.astro.registration.gameplay.ListenerRegistrationHandler;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.xenondevs.invui.InvUI;

import java.util.stream.Stream;

@Getter
public class AstroPlugin extends JavaPlugin {

    private AstroAPI astroAPI;

    @Override
    public void onEnable() {
        new ConfigRegistrationHandler(this).registerObjects();
        this.astroAPI = new AstroAPI();

        InvUI.getInstance().setPlugin(this);
        Stream.of(
                        new ModuleRegistrationHandler(this, this.astroAPI),
                        new CommandRegistrationHandler(this),
                        new ListenerRegistrationHandler(this))
                .forEachOrdered(IRegistrationHandler::registerObjects);
    }

    public void onDisable() {
        this.astroAPI.shutdown();
    }
}

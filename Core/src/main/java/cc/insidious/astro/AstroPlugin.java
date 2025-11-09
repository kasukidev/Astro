package cc.insidious.astro;

import cc.insidious.astro.api.AstroAPI;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.astro.registration.data.ConfigRegistrationHandler;
import cc.insidious.astro.registration.data.ModuleRegistrationHandler;
import cc.insidious.astro.registration.gameplay.CommandRegistrationHandler;
import cc.insidious.astro.registration.gameplay.ListenerRegistrationHandler;
import com.samjakob.spigui.SpiGUI;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.stream.Stream;

@Getter
public class AstroPlugin extends JavaPlugin {

    private AstroAPI astroAPI;
    public SpiGUI spiGUI;

    @Override
    public void onEnable() {
        new ConfigRegistrationHandler(this).registerObjects();
        this.astroAPI = new AstroAPI();
        this.spiGUI = new SpiGUI(this);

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

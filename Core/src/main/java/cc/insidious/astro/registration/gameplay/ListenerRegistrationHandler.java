package cc.insidious.astro.registration.gameplay;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ListenerRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;

    @Override
    public void registerObjects() {
        PluginManager manager = this.instance.getServer().getPluginManager();
        Stream.of()
                .filter(Listener.class::isInstance)
                .map(Listener.class::cast)
                .forEach(listener -> manager.registerEvents(listener, this.instance));
    }
}

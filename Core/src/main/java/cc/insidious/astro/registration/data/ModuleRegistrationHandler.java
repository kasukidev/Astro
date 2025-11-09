package cc.insidious.astro.registration.data;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.AstroAPI;
import cc.insidious.astro.api.customitem.handler.ICustomItemHandler;
import cc.insidious.astro.api.patch.handler.IPatchHandler;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.astro.customitem.CustomItemHandler;
import cc.insidious.astro.patch.PatchHandler;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ModuleRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;
    private final AstroAPI astroAPI;

    @Override
    public void registerObjects() {
        Stream.of(Pair.of(IPatchHandler.class, new PatchHandler(this.instance)),
                        Pair.of(ICustomItemHandler.class, new CustomItemHandler(this.instance)))
                .forEach(pair -> this.astroAPI.register(pair.getKey(), pair.getValue()));
    }
}

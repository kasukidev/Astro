package cc.insidious.astro.registration.data;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.astro.config.LangConfig;
import cc.insidious.astro.config.MainConfig;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ConfigRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;
    private MainConfig mainConfig;
    private LangConfig langConfig;

    @Override
    public void registerObjects() {
        this.mainConfig = new MainConfig(this.instance);
        this.langConfig = new LangConfig(this.instance);
    }
}

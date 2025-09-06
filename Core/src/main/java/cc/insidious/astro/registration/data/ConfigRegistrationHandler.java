package cc.insidious.astro.registration.data;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ConfigRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;

    @Override
    public void registerObjects() {
    }
}

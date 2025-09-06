package cc.insidious.astro.registration.gameplay;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.fethmusmioma.CommandHandler;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class CommandRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;

    @Override
    public void registerObjects() {
        CommandHandler commandHandler = new CommandHandler(this.instance, "astro");

        Stream.of()
                .forEach(commandHandler::registerCommand);
    }
}

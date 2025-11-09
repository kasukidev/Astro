package cc.insidious.astro.registration.gameplay;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.registration.IRegistrationHandler;
import cc.insidious.astro.customitem.command.CommandCustomItem;
import cc.insidious.astro.patch.PatchHandler;
import cc.insidious.astro.patch.command.CommandPatch;
import cc.insidious.fethmusmioma.CommandHandler;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class CommandRegistrationHandler implements IRegistrationHandler {

    private final AstroPlugin instance;

    @Override
    public void registerObjects() {
        CommandHandler commandHandler = new CommandHandler(this.instance, "astro");

        Stream.of(new CommandPatch(this.instance), new CommandCustomItem(this.instance))
                .forEach(commandHandler::registerCommand);
    }
}

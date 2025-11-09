package cc.insidious.astro.customitem;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.customitem.handler.ICustomItemHandler;
import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
import cc.insidious.astro.customitem.impl.TestDirt;
import cc.insidious.astro.patch.impl.anticustomcraft.AntiCustomCraftPatch;
import cc.insidious.astro.patch.impl.antigopple.AntiGopplePatch;
import cc.insidious.astro.patch.impl.antiminecart.AntiMinecartPatch;
import cc.insidious.astro.patch.impl.antiwither.AntiWitherPatch;
import cc.insidious.astro.patch.impl.autorespawn.AutoRespawnPatch;
import cc.insidious.astro.patch.impl.deathxp.DeathXPPatch;
import cc.insidious.astro.patch.impl.enderpearlcooldown.EnderpearlCooldownPatch;
import cc.insidious.astro.patch.impl.entitydupe.EntityDupePatch;
import cc.insidious.astro.patch.impl.nofall.NoFallPatch;
import cc.insidious.astro.patch.impl.xpmultiplier.XPMultiplierPatch;
import com.google.common.collect.Lists;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

public class CustomItemHandler implements ICustomItemHandler {
    private final Map<String, AbstractCustomItem> customItems = new ConcurrentHashMap<>();
    private final AstroPlugin instance;

    public CustomItemHandler(AstroPlugin instance) {
        this.instance = instance;
    }


    @Override
    public void registerCustomItem(AbstractCustomItem abstractCustomItem) {
        this.customItems.put(abstractCustomItem.getCustomItemID(), abstractCustomItem);
    }

    @Override
    public void unregisterCustomItem(String id) {
        this.customItems.remove(id);
    }

    @Override
    public Optional<AbstractCustomItem> getCustomItem(String id) {
        return Optional.ofNullable(this.customItems.get(id));
    }

    @Override
    public Collection<AbstractCustomItem> getAllCustomItems() {
        return Lists.newArrayList(this.customItems.values());
    }

    @Override
    public void load() {
        Stream.of(new TestDirt(this.instance))
                .forEach(this::registerCustomItem);
    }

    @Override
    public void unload() {

    }
}

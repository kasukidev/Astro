package cc.insidious.astro.patch;

import cc.insidious.astro.AstroPlugin;
import cc.insidious.astro.api.patch.handler.IPatchHandler;
import cc.insidious.astro.api.patch.wrapper.AbstractPatch;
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

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

public class PatchHandler implements IPatchHandler {

    private final Map<String, AbstractPatch> patches = new ConcurrentHashMap<>();
    private final AstroPlugin instance;


    public PatchHandler(AstroPlugin instance) {
        this.instance = instance;
    }

    @Override
    public void registerPatch(AbstractPatch abstractPatch) {
        this.patches.put(abstractPatch.getPatchId().toUpperCase(), abstractPatch);
    }

    @Override
    public void unregisterPatch(String patchId) {
        this.patches.remove(patchId.toUpperCase());
    }

    @Override
    public Optional<AbstractPatch> getPatch(String patchName) {
        return Optional.ofNullable(this.patches.get(patchName.toUpperCase()));
    }

    @Override
    public Collection<AbstractPatch> getAllPatches() {
        return this.patches.values();
    }

    @Override
    public void load() {
        Stream.of(new NoFallPatch(this.instance, "NOFALL"),
                        new AutoRespawnPatch(this.instance, "AUTORESPAWN"),
                        new AntiGopplePatch(this.instance, "ANTIGOPPLE"),
                        new EntityDupePatch(this.instance, "ENTITYDUPE"),
                        new AntiCustomCraftPatch(this.instance, "ANTICUSTOMCRAFT"),
                        new AntiMinecartPatch(this.instance, "ANTIMINECART"),
                        new AntiWitherPatch(this.instance, "ANTIWITHER"),
                        new DeathXPPatch(this.instance, "DEATHEXPBOTTLE"),
                        new EnderpearlCooldownPatch(this.instance, "ENDERPEARLCOOLDOWN"),
                        new XPMultiplierPatch(this.instance, "EXPMULTIPLIER"))
                .forEach(patch -> {
                    this.registerPatch(patch);
                    patch.register();
                });
    }

    @Override
    public void unload() {
        this.getAllPatches()
                .forEach(AbstractPatch::unregister);
    }
}

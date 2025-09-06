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
        Stream.of(new NoFallPatch(this.instance, "NoFall"),
                        new AutoRespawnPatch(this.instance, "AutoRespawn"),
                        new AntiGopplePatch(this.instance, "AntiGopple"),
                        new EntityDupePatch(this.instance, "EntityDupe"),
                        new AntiCustomCraftPatch(this.instance, "AntiCustomCraft"),
                        new AntiMinecartPatch(this.instance, "AntiMinecart"),
                        new AntiWitherPatch(this.instance, "AntiWither"),
                        new DeathXPPatch(this.instance, "DeathExpBottle"),
                        new EnderpearlCooldownPatch(this.instance, "EnderPearlCooldown"),
                        new XPMultiplierPatch(this.instance, "ExpMultiplier"))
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

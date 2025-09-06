package cc.insidious.astro.api.patch.handler;

import cc.insidious.astro.api.data.ILoadable;
import cc.insidious.astro.api.patch.wrapper.AbstractPatch;

import java.util.Collection;
import java.util.Optional;

public interface IPatchHandler extends ILoadable {

    void registerPatch(AbstractPatch abstractPatch);

    void unregisterPatch(String patchId);

    Optional<AbstractPatch> getPatch(String patchId);

    Collection<AbstractPatch> getAllPatches();

}

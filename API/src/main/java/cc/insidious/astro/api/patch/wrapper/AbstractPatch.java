package cc.insidious.astro.api.patch.wrapper;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public abstract class AbstractPatch  {

    private final JavaPlugin owner;
    private final String patchId;

    public AbstractPatch(JavaPlugin owner, String patchId) {
        this.owner = owner;
        this.patchId = patchId;
    }
    public abstract void register();
    public abstract void unregister();


}

package cc.insidious.astro.api.customitem.handler;

import cc.insidious.astro.api.customitem.wrapper.AbstractCustomItem;
import cc.insidious.astro.api.data.ILoadable;

import java.util.Collection;
import java.util.Optional;

public interface ICustomItemHandler extends ILoadable {

    void registerCustomItem(AbstractCustomItem abstractCustomItem);

    void unregisterCustomItem(String id);

    Optional<AbstractCustomItem> getCustomItem(String id);

    Collection<AbstractCustomItem> getAllCustomItems();

}

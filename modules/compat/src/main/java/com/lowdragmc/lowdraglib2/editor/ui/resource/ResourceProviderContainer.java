package com.lowdragmc.lowdraglib2.editor.ui.resource;

import com.lowdragmc.lowdraglib2.editor.resource.IResourcePath;
import com.lowdragmc.lowdraglib2.editor.resource.ResourceProvider;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ScrollerView;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ResourceProviderContainer<T> extends UIElement {
    protected ResourceProvider<T> resourceProvider;
    protected ScrollerView scrollerView = new ScrollerView();
    protected Function<IResourcePath, String> nameSupplier = key -> String.valueOf(key);
    protected Predicate<IResourcePath> canEdit = key -> false;
    protected BiConsumer<ResourceProviderContainer<T>, IResourcePath> onEdit = (c, key) -> {};
    protected Function<IResourcePath, UIElement> uiSupplier = key -> createResourceUI(key);

    public ResourceProviderContainer(ResourceProvider<T> resourceProvider) {
        this.resourceProvider = resourceProvider;
        addChild(scrollerView);
    }

    protected UIElement createResourceUI(IResourcePath key) {
        return new UIElement();
    }

    protected void reloadResourceContainer() {}

    protected void selectResource(IResourcePath key) {}
}

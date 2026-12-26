package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;

import java.util.function.BiConsumer;
import java.util.function.Function;

public class Menu<T> extends UIElement {
    public Object items;
    public Function<Object, UIElement> uiProvider;
    public Function<Object, IGuiTexture> hoverTextureProvider;
    public BiConsumer<UIEvent, Object> onNodeClicked;

    public Menu(Object items, Function<Object, UIElement> uiProvider) {
        this.items = items;
        this.uiProvider = uiProvider;
    }

    public Menu<T> setHoverTextureProvider(Function<Object, IGuiTexture> provider) {
        this.hoverTextureProvider = provider;
        return this;
    }

    public Menu<T> setOnNodeClicked(BiConsumer<UIEvent, Object> handler) {
        this.onNodeClicked = handler;
        return this;
    }
}

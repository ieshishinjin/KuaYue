package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public class View extends UIElement {
    protected String title;
    protected Supplier<Component> dynamicName;
    protected boolean canRemove;
    protected ViewContainer container;

    public View(String title) {
        this.title = title == null ? "" : title;
    }

    public View(Component title) {
        this.title = title == null ? "" : title.getString();
    }

    public String getTitle() { return title; }

    public void setDynamicName(Supplier<Component> dynamicName) { this.dynamicName = dynamicName; }
    public void setCanRemove(boolean canRemove) { this.canRemove = canRemove; }
    public boolean canRemove() { return canRemove; }

    public ViewContainer getViewContainer() { return container; }
    public void setViewContainer(ViewContainer container) { this.container = container; }

    protected void onClose() {}

    public void closeView() { onClose(); }

    public UIElement removeSelf() {
        if (getParent() != null) getParent().removeChild(this);
        return this;
    }
}

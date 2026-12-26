package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

public class Dialog extends UIElement {
    public final UIElement overlay = new UIElement();
    public final UIElement content = new UIElement();
    public String title = "";
    public boolean open;

    public Dialog() {
        super();
        addChild(overlay);
        overlay.addChild(content);
    }

    public Dialog setTitle(String title) { this.title = title == null ? "" : title; return this; }
    public Dialog setTitle(net.minecraft.network.chat.Component title) {
        return setTitle(title == null ? "" : title.getString());
    }

    public Dialog addContent(UIElement element) {
        content.addChild(element);
        return this;
    }

    public Dialog addContent(net.minecraft.network.chat.Component text) {
        return addContent(new Label().setText(text));
    }

    public void show() {
        open = true;
    }

    public Dialog show(UIElement root) {
        open = true;
        if (root != null && getParent() != root) root.addChild(this);
        return this;
    }

    public Dialog addButton(Button button) {
        addChild(button);
        return this;
    }

    public Dialog setOnClose(Runnable onClose) { return this; }

    public Dialog setAutoClose(boolean autoClose) { return this; }

    public void hide() { close(); }

    public static Dialog showCheckBox(String title, String message, java.util.function.Consumer<Boolean> callback) {
        return new Dialog().setTitle(title);
    }

    public static Dialog stringEditorDialog(String title, String initial, Object unused, java.util.function.Consumer<String> callback) {
        return new Dialog().setTitle(title);
    }

    public void close() {
        open = false;
        if (getParent() != null) {
            UIElement root = getParent();
            if (root.getParent() != null && root != root.getParent()) {
                // Keep the tree intact; Dialog is usually the overlay owner.
            }
        }
    }
}

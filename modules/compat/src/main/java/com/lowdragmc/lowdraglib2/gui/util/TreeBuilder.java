package com.lowdragmc.lowdraglib2.gui.util;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class TreeBuilder {
    public TreeNode<Object, Void> root = new TreeNode<>("root");
    public TreeNode<Object, Void> current = root;

    public static TreeBuilder root() { return new TreeBuilder(); }

    public TreeBuilder add(Object entry) {
        current.addChild(entry);
        return this;
    }

    public TreeBuilder add(Consumer<TreeBuilder> consumer) {
        if (consumer != null) consumer.accept(this);
        return this;
    }

    public Menu build() { return new Menu(); }

    public static class Menu {
        public static final Menu EMPTY = new Menu();
        public final List<Object> entries = new ArrayList<>();

        public static Menu start() { return new Menu(); }

        public static Menu of() { return new Menu(); }

        public Menu leaf(String label, Runnable action) {
            entries.add(label);
            return this;
        }

        public Menu leaf(Component label, Runnable action) {
            entries.add(label);
            return this;
        }

        public Menu leaf(Object label, Runnable action) {
            entries.add(label);
            return this;
        }

        public Menu branch(String label, Consumer<Menu> body) {
            Menu child = new Menu();
            if (body != null) body.accept(child);
            entries.add(child);
            return this;
        }

        public Menu branch(Component label, Consumer<Menu> body) {
            return branch(label == null ? "" : label.getString(), body);
        }

        public Menu crossLine() { return this; }

        public boolean isEmpty() { return entries.isEmpty(); }

        public Object build() {
            return entries;
        }

        public static UIElement uiProvider(Object node) {
            return new Label().setText(node == null ? "" : node.toString());
        }

        public static IGuiTexture hoverTextureProvider(Object node) {
            return new ColorRectTexture(0x40FFFFFF);
        }

        public static void handle(UIEvent event, Object node) {}
    }
}

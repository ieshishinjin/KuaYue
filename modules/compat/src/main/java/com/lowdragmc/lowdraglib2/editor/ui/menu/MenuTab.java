package com.lowdragmc.lowdraglib2.editor.ui.menu;

import com.lowdragmc.lowdraglib2.editor.ui.Editor;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.util.TreeBuilder;
import net.minecraft.network.chat.Component;

public abstract class MenuTab extends UIElement {
    protected final Editor editor;

    public MenuTab(Editor editor) { this.editor = editor; }

    protected abstract Component getComponent();

    protected TreeBuilder.Menu createDefaultMenu() { return TreeBuilder.Menu.start(); }

    public MenuTab createMenuTab() { return this; }
}

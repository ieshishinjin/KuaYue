package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

public class Editor extends UIElement {
    protected final WindowNode rootWindow = new WindowNode(null);
    protected final WindowNode leftWindow = new WindowNode(rootWindow);
    protected final WindowNode centerWindow = new WindowNode(rootWindow);
    protected final WindowNode rightWindow = new WindowNode(rootWindow);
    protected final WindowNode bottomWindow = new WindowNode(rootWindow);
    protected final UIElement menuContainer = new UIElement();
    public final UIElement topPlaceholder = new UIElement();

    public Editor() {
        super();
        rootWindow.leftTop.addChild(menuContainer);
        addChild(rootWindow);
    }

    public UIElement getMenuContainer() { return menuContainer; }

    public void initEditorSettings() {}
    public void initMenus() {}
    public void onPrepareInspectorView() {}
    public void onPrepareHistoryView() {}
    public void onPrepareResourceView() {}
    public Editor createNewEditorInstance() { return new Editor(); }
    public net.minecraft.network.chat.Component getTitle() { return net.minecraft.network.chat.Component.empty(); }
    public void close() {}
}

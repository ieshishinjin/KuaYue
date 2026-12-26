package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

import java.util.function.Consumer;

public class DockNode extends UIElement {
    public final ViewContainer viewContainer = new ViewContainer();

    public DockNode() {
        addChild(viewContainer);
    }

    public ViewContainer addView(View view) { viewContainer.addView(view); return viewContainer; }
    public ViewContainer addViews(View... views) { viewContainer.addViews(views); return viewContainer; }
    public ViewContainer selectView(View view) { viewContainer.selectView(view); return viewContainer; }
    public View getViewContainer() { return null; }
}

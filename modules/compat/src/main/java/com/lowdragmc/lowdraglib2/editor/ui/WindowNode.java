package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

import java.util.function.Consumer;

public class WindowNode extends UIElement {
    public final WindowNode parent;
    public final DockNode leftTop = new DockNode();
    public final DockNode leftBottom = new DockNode();
    public final DockNode rightTop = new DockNode();
    public final DockNode rightBottom = new DockNode();
    public final DockNode center = new DockNode();

    public WindowNode(WindowNode parent) {
        this.parent = parent;
        addChild(leftTop);
        addChild(center);
        addChild(rightTop);
    }

    public WindowNode getParentWindow() { return parent; }
    public WindowNode splitStyle(Consumer<SplitStyle> consumer) {
        if (consumer != null) consumer.accept(new SplitStyle());
        return this;
    }

    public DockNode getLeftTop() { return leftTop; }
    public DockNode getLeftBottom() { return leftBottom; }
    public DockNode getRightTop() { return rightTop; }
    public DockNode getRightBottom() { return rightBottom; }
    public DockNode getCenter() { return center; }
}

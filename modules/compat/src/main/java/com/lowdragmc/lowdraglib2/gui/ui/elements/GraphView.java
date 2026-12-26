package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

public class GraphView extends UIElement {
    public final UIElement contentRoot = new UIElement();
    protected float zoom = 1.0f;
    protected float offsetX, offsetY;

    public GraphView() {
        super();
        addChild(contentRoot);
    }

    public UIElement addContentChild(UIElement child) {
        contentRoot.addChild(child);
        return this;
    }

    public void clearAllContentChildren() {
        contentRoot.clearChildren();
    }

    public float getContentWidth() { return contentRoot.getSizeWidth(); }
    public float getContentHeight() { return contentRoot.getSizeHeight(); }
    public float getZoom() { return zoom; }
    public float getScale() { return zoom; }
    public float getOffsetX() { return offsetX; }
    public float getOffsetY() { return offsetY; }
    public void setOffsetX(float offsetX) { this.offsetX = offsetX; }
    public void setOffsetY(float offsetY) { this.offsetY = offsetY; }
    public void setZoom(float zoom) { this.zoom = zoom; }

    public void fit(float minX, float minY, float width, float height, float padding) {
        contentRoot.setSize(width, height);
    }

    public void center() {}

    public GraphView graphViewStyle(java.util.function.Consumer<GraphViewStyle> consumer) {
        if (consumer != null) consumer.accept(new GraphViewStyle());
        return this;
    }

    public static class GraphViewStyle {
        public GraphViewStyle minScale(float v) { return this; }
        public GraphViewStyle maxScale(float v) { return this; }
        public GraphViewStyle allowPan(boolean v) { return this; }
        public GraphViewStyle allowZoom(boolean v) { return this; }
        public GraphViewStyle allowDrag(boolean v) { return this; }
    }
}

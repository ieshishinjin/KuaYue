package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.gui.ui.style.ScrollerStyle;

import java.util.function.Consumer;

public class ScrollerView extends UIElement {
    public final UIElement content = new UIElement();
    public final UIElement viewPort = new UIElement();
    public final UIElement viewContainer = new UIElement();
    public final UIElement verticalContainer = content;
    public final ScrollBar verticalScroller = new ScrollBar();
    public final ScrollBar horizontalScroller = new ScrollBar();

    public ScrollerView() {
        viewPort.addChild(content);
        viewContainer.addChild(viewPort);
        super.addChild(viewContainer);
    }

    public ScrollerView scrollerStyle(Consumer<ScrollerStyle> consumer) {
        if (consumer != null) consumer.accept(scrollerStyle);
        return this;
    }

    @Override
    public UIElement addChild(UIElement child) {
        if (child == content || child == viewPort || child == viewContainer) return super.addChild(child);
        content.addChild(child);
        return this;
    }

    public ScrollerView addScrollViewChild(UIElement child) {
        content.addChild(child);
        return this;
    }

    public ScrollerView clearAllScrollViewChildren() {
        content.clearChildren();
        return this;
    }

    public UIElement getContent() { return content; }

    public static class ScrollBar {
        public float value;
        public float minValue;
        public float maxValue;
        public void setValue(float value) { this.value = value; }
        public void setValue(float value, boolean notify) { this.value = value; }
        public float getValue() { return value; }
    }
}

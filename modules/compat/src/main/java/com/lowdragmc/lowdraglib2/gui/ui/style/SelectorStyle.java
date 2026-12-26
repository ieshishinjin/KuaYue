package com.lowdragmc.lowdraglib2.gui.ui.style;

public class SelectorStyle {
    public int maxItemCount = 9;

    public SelectorStyle maxItemCount(int maxItemCount) { this.maxItemCount = maxItemCount; return this; }
    public float scrollerViewHeight = 100f;
    public SelectorStyle scrollerViewHeight(float height) { this.scrollerViewHeight = height; return this; }
}

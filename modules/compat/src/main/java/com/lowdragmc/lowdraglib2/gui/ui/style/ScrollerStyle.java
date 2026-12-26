package com.lowdragmc.lowdraglib2.gui.ui.style;

import com.lowdragmc.lowdraglib2.gui.ui.data.ScrollDisplay;
import com.lowdragmc.lowdraglib2.gui.ui.data.ScrollerMode;

public class ScrollerStyle {
    public ScrollerMode mode = ScrollerMode.VERTICAL;
    public boolean adaptiveHeight;
    public ScrollDisplay verticalScrollDisplay = ScrollDisplay.AUTO;
    public ScrollDisplay horizontalScrollDisplay = ScrollDisplay.AUTO;

    public ScrollerStyle mode(ScrollerMode mode) { this.mode = mode; return this; }
    public ScrollerStyle adaptiveHeight(boolean adaptiveHeight) { this.adaptiveHeight = adaptiveHeight; return this; }
    public ScrollerStyle verticalScrollDisplay(ScrollDisplay display) { this.verticalScrollDisplay = display; return this; }
    public ScrollerStyle horizontalScrollDisplay(ScrollDisplay display) { this.horizontalScrollDisplay = display; return this; }
}

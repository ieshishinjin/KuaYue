package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.style.ToggleStyle;

import java.util.function.Consumer;

public class Switch extends UIElement {
    public boolean on;

    public Switch() {}

    public Switch setOn(boolean on) { this.on = on; return this; }

    public Switch setOn(boolean on, boolean notify) { this.on = on; return this; }

    public boolean isOn() { return on; }

    public Switch setOnToggleChanged(Consumer<Boolean> listener) { return this; }

    public Switch toggleStyle(Consumer<ToggleStyle> consumer) { return this; }
}

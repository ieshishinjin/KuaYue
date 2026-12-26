package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.ToggleStyle;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class Toggle extends UIElement {
    public boolean on;
    public boolean hasText = true;
    public Component text = Component.empty();

    public Toggle() {}

    public Toggle setText(String text, boolean omitTextShadow) {
        this.text = Component.literal(text == null ? "" : text);
        this.hasText = true;
        return this;
    }

    public Toggle setText(Component text, boolean omitTextShadow) {
        this.text = text == null ? Component.empty() : text;
        this.hasText = true;
        return this;
    }

    public Toggle setOn(boolean on, boolean notify) {
        this.on = on;
        return this;
    }

    public Toggle setOn(boolean on) {
        return setOn(on, true);
    }

    public boolean isOn() { return on; }

    public Toggle setOnToggleChanged(Consumer<Boolean> listener) {
        return this;
    }

    public Toggle textStyle(Consumer<TextStyle> consumer) {
        if (consumer != null) consumer.accept(textStyle);
        return this;
    }

    public Toggle toggleStyle(Consumer<ToggleStyle> consumer) {
        if (consumer != null) consumer.accept(toggleStyle);
        return this;
    }
}

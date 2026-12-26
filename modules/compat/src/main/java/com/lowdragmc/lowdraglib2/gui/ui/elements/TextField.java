package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextFieldStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class TextField extends UIElement {
    public String value = "";
    public Component placeholder;

    public TextField() {}

    public TextField setValue(String value, boolean notify) {
        this.value = value == null ? "" : value;
        return this;
    }

    public TextField setText(String value, boolean notify) {
        return setValue(value, notify);
    }

    public String getValue() { return value; }

    public String getRawText() { return value == null ? "" : value; }

    public TextField setCursor(int cursor) { return this; }
    public int getCursorPos() { return value == null ? 0 : value.length(); }

    public TextField setTextValidator(java.util.function.Predicate<String> validator) { return this; }

    public TextField setTextResponder(java.util.function.Consumer<String> responder) {
        return this;
    }

    public TextField textFieldStyle(Consumer<TextFieldStyle> consumer) {
        if (consumer != null) consumer.accept(textFieldStyle);
        this.placeholder = textFieldStyle.placeholder;
        return this;
    }

    @Override
    public void drawContents(GUIContext context) {
        var font = Minecraft.getInstance().font;
        String shown = value == null ? "" : value;
        if (shown.isEmpty() && placeholder != null) {
            context.graphics.drawString(font, placeholder, (int) getPositionX() + 4,
                    (int) (getPositionY() + (getSizeHeight() - font.lineHeight) / 2f), 0xFF808080, false);
        } else {
            context.graphics.drawString(font, shown, (int) getPositionX() + 4,
                    (int) (getPositionY() + (getSizeHeight() - font.lineHeight) / 2f), 0xFFFFFFFF, false);
        }
        super.drawContents(context);
    }
}

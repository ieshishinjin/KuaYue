package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class Label extends UIElement {
    public Component text = Component.empty();

    public Label() {}

    public Label(Component text) { setText(text); }
    public Label(String text) { setText(text); }

    public Label setText(Component text) {
        this.text = text == null ? Component.empty() : text;
        return this;
    }

    public Label setText(String text) {
        return setText(Component.literal(text == null ? "" : text));
    }

    public Label setText(String text, boolean omitTextShadow) {
        return setText(text);
    }

    public Label setText(Component text, boolean omitTextShadow) {
        return setText(text);
    }

    public Component getText() { return text; }

    public Label textStyle(Consumer<TextStyle> consumer) {
        if (consumer != null) consumer.accept(textStyle);
        return this;
    }

    @Override
    public void drawContents(GUIContext context) {
        if (text != null && !text.getString().isEmpty()) {
            var font = Minecraft.getInstance().font;
            context.graphics.drawString(font, text, (int) getPositionX(), (int) getPositionY(),
                    textStyle.textColor, textStyle.textShadow);
        }
        super.drawContents(context);
    }
}

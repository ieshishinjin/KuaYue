package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.gui.ui.style.ButtonStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class Button extends UIElement {
    public boolean hasText = true;
    public boolean pressed;
    public boolean toggled;
    public Component text = Component.empty();

    public Button() {}

    public Button(Component text, Consumer<UIEvent> onClick) {
        setText(text);
        setOnClick(onClick);
    }

    public Button(String text, Consumer<UIEvent> onClick) {
        setText(text);
        setOnClick(onClick);
    }

    public Button noText() {
        hasText = false;
        text = Component.empty();
        return this;
    }

    public Button setText(Component text) {
        this.text = text == null ? Component.empty() : text;
        this.hasText = true;
        return this;
    }

    public Button setText(Component text, boolean omitTextShadow) {
        return setText(text);
    }

    public Button setText(String text) {
        return setText(Component.literal(text == null ? "" : text));
    }

    public Button setText(String text, boolean omitTextShadow) {
        return setText(text);
    }

    public Button setOnClick(Consumer<UIEvent> listener) {
        super.setOnClick(listener);
        return this;
    }

    public Button buttonStyle(Consumer<ButtonStyle> consumer) {
        if (consumer != null) consumer.accept(buttonStyle);
        return this;
    }

    public Button textStyle(Consumer<TextStyle> consumer) {
        if (consumer != null) consumer.accept(textStyle);
        return this;
    }

    public Button setActive(boolean active) {
        super.setActive(active);
        setVisible(active);
        return this;
    }

    public Button addPreIcon(com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture icon) {
        return this;
    }

    public Button setPressed(boolean pressed) { this.pressed = pressed; return this; }
    public boolean isPressed() { return pressed; }
    public Button setToggled(boolean toggled) { this.toggled = toggled; return this; }
    public boolean isToggled() { return toggled; }

    @Override
    public void drawBackgroundTexture(GUIContext context) {
        var texture = pressed ? buttonStyle.pressedTexture : buttonStyle.baseTexture;
        if (texture != null) texture.draw(context, getPositionX(), getPositionY(), getSizeWidth(), getSizeHeight());
        else super.drawBackgroundTexture(context);
    }

    @Override
    public void drawContents(GUIContext context) {
        if (hasText && text != null && !text.getString().isEmpty()) {
            var font = Minecraft.getInstance().font;
            int color = textStyle.textColor;
            context.graphics.drawCenteredString(font, text,
                    (int) (getPositionX() + getSizeWidth() / 2f),
                    (int) (getPositionY() + (getSizeHeight() - font.lineHeight) / 2f), color);
        }
        super.drawContents(context);
    }
}

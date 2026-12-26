package com.lowdragmc.lowdraglib2.gui.ui.style;

import net.minecraft.network.chat.Component;

public class TextFieldStyle {
    public Component placeholder;

    public TextFieldStyle placeholder(Component placeholder) { this.placeholder = placeholder; return this; }
    public TextFieldStyle placeholder(String placeholder) { this.placeholder = Component.literal(placeholder); return this; }
    public float fontSize = 1.0f;
    public int textColor = 0xFFFFFFFF;
    public TextFieldStyle fontSize(float fontSize) { this.fontSize = fontSize; return this; }
    public TextFieldStyle textColor(int color) { this.textColor = color; return this; }
    public boolean textShadow = true;
    public TextFieldStyle textShadow(boolean textShadow) { this.textShadow = textShadow; return this; }
    public int cursorColor = 0xFFFFFFFF;
    public TextFieldStyle cursorColor(int color) { this.cursorColor = color; return this; }
    public com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture focusOverlay;
    public TextFieldStyle focusOverlay(com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture overlay) { this.focusOverlay = overlay; return this; }
}

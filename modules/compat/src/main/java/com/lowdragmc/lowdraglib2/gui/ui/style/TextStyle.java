package com.lowdragmc.lowdraglib2.gui.ui.style;

import com.lowdragmc.lowdraglib2.gui.ui.data.Horizontal;
import com.lowdragmc.lowdraglib2.gui.ui.data.TextWrap;
import com.lowdragmc.lowdraglib2.gui.ui.data.Vertical;
import net.minecraft.resources.ResourceLocation;

public class TextStyle {
    public ResourceLocation font;
    public float fontSize = 1.0f;
    public int textColor = 0xFFFFFFFF;
    public TextWrap textWrap = TextWrap.HIDE;
    public float lineSpacing = 0.0f;
    public boolean textShadow = true;
    public Horizontal horizontal = Horizontal.LEFT;
    public Vertical vertical = Vertical.TOP;
    public boolean adaptiveHeight;

    public TextStyle font(ResourceLocation font) { this.font = font; return this; }
    public float fontSize() { return fontSize; }
    public TextStyle fontSize(float fontSize) { this.fontSize = fontSize; return this; }
    public TextStyle textColor(int color) { this.textColor = color; return this; }
    public TextStyle textWrap(TextWrap wrap) { this.textWrap = wrap; return this; }
    public TextStyle lineSpacing(float spacing) { this.lineSpacing = spacing; return this; }
    public TextStyle textShadow(boolean shadow) { this.textShadow = shadow; return this; }
    public TextStyle textAlignHorizontal(Horizontal horizontal) { this.horizontal = horizontal; return this; }
    public TextStyle textAlignVertical(Vertical vertical) { this.vertical = vertical; return this; }
    public TextStyle adaptiveHeight(boolean adaptiveHeight) { this.adaptiveHeight = adaptiveHeight; return this; }
    public boolean adaptiveWidth = true;
    public TextStyle adaptiveWidth(boolean adaptiveWidth) { this.adaptiveWidth = adaptiveWidth; return this; }
    public TextStyle bold(boolean bold) { return this; }
    public TextStyle italic(boolean italic) { return this; }
    public TextStyle underline(boolean underline) { return this; }
}

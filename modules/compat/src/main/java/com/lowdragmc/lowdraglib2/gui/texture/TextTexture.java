package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class TextTexture implements IGuiTexture {
    public Component text;
    public int color = 0xFFFFFFFF;
    public boolean shadow = true;

    public TextTexture(String text) { this(Component.literal(text == null ? "" : text)); }
    public TextTexture(Component text) { this.text = text == null ? Component.empty() : text; }

    public TextTexture setColor(int color) {
        this.color = color;
        return this;
    }

    public TextTexture setShadow(boolean shadow) {
        this.shadow = shadow;
        return this;
    }

    @Override
    public TextTexture copy() { return new TextTexture(text); }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (text == null || text.getString().isEmpty()) return;
        int tx = (int) x;
        int ty = (int) (y + Math.max(0, (height - mc.font.lineHeight) / 2f));
        if (width > 0) {
            String s = mc.font.plainSubstrByWidth(text.getString(), (int) width);
            graphics.drawString(mc.font, s, tx, ty, color, shadow);
        } else {
            graphics.drawString(mc.font, text, tx, ty, color, shadow);
        }
    }
}

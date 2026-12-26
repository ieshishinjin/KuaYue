package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.gui.GuiGraphics;

public class ColorRectTexture implements IGuiTexture {
    public int color;

    public ColorRectTexture(int color) { this.color = color; }
    public ColorRectTexture() { this(0xFFFFFFFF); }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        drawInternal(graphics, mouseX, mouseY, x, y, width, height, partialTick);
    }

    public void drawInternal(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                             float width, float height, float partialTick) {
        if (width <= 0 || height <= 0) return;
        graphics.fill((int) x, (int) y, (int) (x + width), (int) (y + height), color);
    }

    @Override
    public ColorRectTexture copy() { return new ColorRectTexture(color); }

    @Override
    public IGuiTexture setColor(int color) {
        this.color = color;
        return this;
    }
}

package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.gui.GuiGraphics;

public class ColorBorderTexture implements IGuiTexture {
    public int thickness;
    public int color;

    public ColorBorderTexture(int thickness, int color) {
        this.thickness = thickness;
        this.color = color;
    }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        if (width <= 0 || height <= 0) return;
        int x0 = (int) x, y0 = (int) y, x1 = (int) (x + width), y1 = (int) (y + height);
        int t = Math.max(1, thickness);
        graphics.fill(x0, y0, x1, y0 + t, color);
        graphics.fill(x0, y1 - t, x1, y1, color);
        graphics.fill(x0, y0 + t, x0 + t, y1 - t, color);
        graphics.fill(x1 - t, y0 + t, x1, y1 - t, color);
    }

    @Override
    public ColorBorderTexture copy() { return new ColorBorderTexture(thickness, color); }

    @Override
    public IGuiTexture setColor(int color) {
        this.color = color;
        return this;
    }
}

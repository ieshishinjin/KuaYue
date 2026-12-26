package com.lowdragmc.lowdraglib2.gui.texture;

import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import net.minecraft.client.gui.GuiGraphics;

@FunctionalInterface
public interface IGuiTexture {
    IGuiTexture EMPTY = (graphics, mouseX, mouseY, x, y, width, height, partialTick) -> {};

    void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
              float width, float height, float partialTick);

    default void draw(GUIContext context, float x, float y, float width, float height) {
        draw(context.graphics, (float) context.mouseX, (float) context.mouseY, x, y, width, height, context.partialTick);
    }

    default IGuiTexture copy() { return this; }

    default IGuiTexture setColor(int color) { return this; }

    default IGuiTexture setHoverTexture(IGuiTexture texture) { return this; }
}

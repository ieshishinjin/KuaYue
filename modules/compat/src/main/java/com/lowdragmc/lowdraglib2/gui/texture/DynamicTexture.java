package com.lowdragmc.lowdraglib2.gui.texture;

import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import net.minecraft.client.gui.GuiGraphics;

import java.util.function.Supplier;

public class DynamicTexture implements IGuiTexture {
    private final Supplier<IGuiTexture> supplier;

    public DynamicTexture(Supplier<IGuiTexture> supplier) { this.supplier = supplier; }

    public static IGuiTexture of(Supplier<IGuiTexture> supplier) { return new DynamicTexture(supplier); }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        IGuiTexture texture = supplier == null ? null : supplier.get();
        if (texture != null) texture.draw(graphics, mouseX, mouseY, x, y, width, height, partialTick);
    }

    @Override
    public void draw(GUIContext context, float x, float y, float width, float height) {
        IGuiTexture texture = supplier == null ? null : supplier.get();
        if (texture != null) texture.draw(context, x, y, width, height);
    }
}

package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GuiTextureGroup implements IGuiTexture {
    public final List<IGuiTexture> textures = new ArrayList<>();

    public GuiTextureGroup(IGuiTexture... textures) {
        this.textures.addAll(Arrays.asList(textures));
    }

    public GuiTextureGroup(List<IGuiTexture> textures) {
        this.textures.addAll(textures);
    }

    public static GuiTextureGroup of(IGuiTexture... textures) {
        return new GuiTextureGroup(textures);
    }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        for (IGuiTexture texture : textures) {
            if (texture != null) texture.draw(graphics, mouseX, mouseY, x, y, width, height, partialTick);
        }
    }

    @Override
    public void draw(com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext context,
                     float x, float y, float width, float height) {
        for (IGuiTexture texture : textures) {
            if (texture != null) texture.draw(context, x, y, width, height);
        }
    }

    @Override
    public GuiTextureGroup copy() {
        GuiTextureGroup copy = new GuiTextureGroup();
        for (IGuiTexture texture : textures) copy.textures.add(texture == null ? null : texture.copy());
        return copy;
    }
}

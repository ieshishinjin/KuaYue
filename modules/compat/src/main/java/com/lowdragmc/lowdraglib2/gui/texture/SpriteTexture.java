package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class SpriteTexture implements IGuiTexture {
    public ResourceLocation sprite;
    public int spriteX, spriteY, spriteWidth, spriteHeight;
    public int color = 0xFFFFFFFF;

    public SpriteTexture() {}

    public SpriteTexture(ResourceLocation sprite) {
        this.sprite = sprite;
    }

    public static SpriteTexture of(ResourceLocation sprite) {
        return new SpriteTexture(sprite);
    }

    public static SpriteTexture of(String sprite) {
        ResourceLocation location = ResourceLocation.tryParse(sprite);
        return new SpriteTexture(location == null ? new ResourceLocation(sprite) : location);
    }

    public SpriteTexture setSprite(int x, int y, int width, int height) {
        this.spriteX = x;
        this.spriteY = y;
        this.spriteWidth = width;
        this.spriteHeight = height;
        return this;
    }

    @Override
    public SpriteTexture copy() {
        SpriteTexture copy = new SpriteTexture(sprite);
        copy.spriteX = spriteX;
        copy.spriteY = spriteY;
        copy.spriteWidth = spriteWidth;
        copy.spriteHeight = spriteHeight;
        copy.color = color;
        return copy;
    }

    @Override
    public IGuiTexture setColor(int color) {
        this.color = color;
        return this;
    }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        if (sprite == null || width <= 0 || height <= 0) return;
        graphics.pose().pushPose();
        int a = color >>> 24 & 0xFF, r = color >> 16 & 0xFF, g = color >> 8 & 0xFF, b = color & 0xFF;
        float scale = 1.0f / 256.0f;
        if (r != 0xFF || g != 0xFF || b != 0xFF || a != 0xFF) {
            com.mojang.blaze3d.systems.RenderSystem.setShaderColor(r / 255f, g / 255f, b / 255f, a / 255f);
        }
        if (spriteWidth > 0 && spriteHeight > 0) {
            graphics.blit(sprite, (int) x, (int) y, (int) width, (int) height,
                    spriteX, spriteY, spriteWidth, spriteHeight, 256, 256);
        } else {
            graphics.blit(sprite, (int) x, (int) y, 0, 0, (int) width, (int) height, 256, 256);
        }
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        graphics.pose().popPose();
    }
}

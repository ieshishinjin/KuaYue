package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class ItemStackTexture implements IGuiTexture {
    public ItemStack stack;

    public ItemStackTexture(ItemStack stack) { this.stack = stack; }

    @Override
    public void draw(GuiGraphics graphics, float mouseX, float mouseY, float x, float y,
                     float width, float height, float partialTick) {
        if (stack == null || stack.isEmpty()) return;
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0);
        graphics.pose().scale(width / 16.0f, height / 16.0f, 1.0f);
        graphics.renderItem(stack, 0, 0);
        graphics.pose().popPose();
    }

    @Override
    public ItemStackTexture copy() { return new ItemStackTexture(stack); }
}

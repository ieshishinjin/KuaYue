package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.texture.ColorBorderTexture;
import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ItemSlot extends UIElement {
    public static final IGuiTexture ITEM_SLOT_TEXTURE = new ColorBorderTexture(1, 0xFF808080);
    public Slot slot;
    public ItemStack displayStack = ItemStack.EMPTY;

    public ItemSlot() {}

    public ItemSlot(Slot slot) {
        this.slot = slot;
    }

    public Slot getSlot() { return slot; }

    public ItemSlot setItem(ItemStack stack) {
        this.displayStack = stack == null ? ItemStack.EMPTY : stack;
        if (this.slot != null) this.slot.set(displayStack);
        return this;
    }

    @Override
    public void drawContents(GUIContext context) {
        ItemStack stack = slot != null ? slot.getItem() : displayStack;
        if (stack != null && !stack.isEmpty()) {
            context.graphics.renderItem(stack, (int) getPositionX() + 1, (int) getPositionY() + 1);
            context.graphics.renderItemDecorations(Minecraft.getInstance().font, stack,
                    (int) getPositionX() + 1, (int) getPositionY() + 1);
        }
        super.drawContents(context);
    }
}

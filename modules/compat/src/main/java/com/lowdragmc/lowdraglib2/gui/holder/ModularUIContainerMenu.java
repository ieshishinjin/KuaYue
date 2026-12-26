package com.lowdragmc.lowdraglib2.gui.holder;

import com.lowdragmc.lowdraglib2.gui.factory.PlayerUIMenuType;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ItemSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ModularUIContainerMenu extends AbstractContainerMenu {
    public final PlayerUIMenuType.PlayerUIHolder modelUiHolder;
    public final PlayerUIMenuType.PlayerUIHolder uiHolder;
    public final List<UIElement> slotElements = new ArrayList<>();
    private ModularUI modularUI;

    public ModularUIContainerMenu(MenuType<?> type, int containerId, Inventory inventory,
                                  PlayerUIMenuType.PlayerUIHolder holder) {
        super(type, containerId);
        this.modelUiHolder = holder;
        this.uiHolder = holder;
        Player player = inventory.player;
        if (holder != null) {
            modularUI = holder.createUI(player);
            collectSlots(modularUI, inventory);
        }
    }

    private void collectSlots(ModularUI ui, Inventory inventory) {
        if (ui == null || ui.ui == null || ui.ui.rootElement == null) return;
        List<UIElement> pending = new ArrayList<>();
        pending.add(ui.ui.rootElement);
        while (!pending.isEmpty()) {
            UIElement element = pending.remove(pending.size() - 1);
            if (element instanceof ItemSlot itemSlot && itemSlot.slot != null) {
                slotElements.add(itemSlot);
                addSlot(itemSlot.slot);
            }
            pending.addAll(element.getChildren());
        }
    }

    public ModularUI getModularUI() { return modularUI; }

    public void serverTick() {}

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();
        if (!moveItemStackTo(stack, 0, slots.size(), false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return uiHolder == null || uiHolder.isStillValid(player);
    }
}

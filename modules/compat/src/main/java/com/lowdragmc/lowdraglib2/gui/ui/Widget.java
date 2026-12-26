package com.lowdragmc.lowdraglib2.gui.ui;

import net.minecraft.client.gui.GuiGraphics;

public class Widget {
    protected final ModularUI modularUI;
    protected boolean focused;

    public Widget(ModularUI modularUI) { this.modularUI = modularUI; }

    public void setFocused(boolean focused) { this.focused = focused; }
    public boolean isFocused() { return focused; }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        modularUI.render(graphics, mouseX, mouseY, partialTick);
    }

    public void mouseMoved(double mouseX, double mouseY) {
        modularUI.mouseMoved(mouseX, mouseY);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return modularUI.mouseClicked(mouseX, mouseY, button);
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return modularUI.mouseReleased(mouseX, mouseY, button);
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return modularUI.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        return modularUI.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return modularUI.keyPressed(keyCode, scanCode, modifiers);
    }

    public boolean charTyped(char codePoint, int modifiers) {
        return modularUI.charTyped(codePoint, modifiers);
    }
}

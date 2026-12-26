package com.lowdragmc.lowdraglib2.gui.holder;

import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ModularUIScreen extends Screen {
    protected final ModularUI modularUI;

    public ModularUIScreen(ModularUI modularUI, Component title) {
        super(title == null ? Component.empty() : title);
        this.modularUI = modularUI;
        if (modularUI != null) {
            modularUI.setScreen(this);
            modularUI.init(176, 166);
        }
    }

    public ModularUIScreen(ModularUI modularUI, String title) {
        this(modularUI, Component.literal(title == null ? "" : title));
    }

    @Override
    public void init() {
        super.init();
        if (modularUI != null) modularUI.init(width, height);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void removed() {
        super.removed();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (modularUI != null) modularUI.getWidget().render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void renderBackground(GuiGraphics graphics) {
        renderTransparentBackground(graphics);
    }

    /** 1.21-style helper kept so KuaYue screens can share one backdrop path. */
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
    }

    protected void renderTransparentBackground(GuiGraphics graphics) {
        graphics.fillGradient(0, 0, width, height, 0xC0101010, 0xD0101010);
    }

    protected void renderPanorama(GuiGraphics graphics, float partialTick) {
        renderTransparentBackground(graphics);
    }

    protected void renderBlurredBackground(float partialTick) {}

    protected void renderMenuBackground(GuiGraphics graphics) {
        renderTransparentBackground(graphics);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (modularUI != null && modularUI.getWidget().mouseClicked(mouseX, mouseY, button)) return true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (modularUI != null && modularUI.getWidget().mouseReleased(mouseX, mouseY, button)) return true;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (modularUI != null && modularUI.getWidget().mouseDragged(mouseX, mouseY, button, dragX, dragY)) return true;
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollDelta) {
        return mouseScrolled(mouseX, mouseY, 0.0, scrollDelta);
    }

    /** 1.21-style overload kept for subclasses that also report horizontal scrolling. */
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (modularUI != null && modularUI.getWidget().mouseScrolled(mouseX, mouseY, scrollX, scrollY)) return true;
        return super.mouseScrolled(mouseX, mouseY, scrollY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (modularUI != null && modularUI.getWidget().keyPressed(keyCode, scanCode, modifiers)) return true;
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        if (modularUI != null && modularUI.getWidget().charTyped(codePoint, modifiers)) return true;
        return super.charTyped(codePoint, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

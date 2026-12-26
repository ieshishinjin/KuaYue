package com.lowdragmc.lowdraglib2.gui.ui.rendering;

import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;

import java.util.ArrayList;
import java.util.List;

public class GUIContext {
    public ModularUI modularUI;
    public GuiGraphics graphics;
    public double mouseX, mouseY;
    public float partialTick;
    public final List<Object> visualLayers = new ArrayList<>();
    public final List<ScreenRectangle> scissorStack = new ArrayList<>();

    public GUIContext(ModularUI modularUI, GuiGraphics graphics, double mouseX, double mouseY, float partialTick) {
        this.modularUI = modularUI;
        this.graphics = graphics;
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.partialTick = partialTick;
    }

    public static GUIContext of(ModularUI modularUI, GuiGraphics graphics, double mouseX, double mouseY, float partialTick) {
        return new GUIContext(modularUI, graphics, mouseX, mouseY, partialTick);
    }

    public void callPostRendering() {}

    public void enableScissor(float x, float y, float width, float height) {
        scissorStack.add(new ScreenRectangle((int) x, (int) y, (int) width, (int) height));
        if (graphics != null) graphics.enableScissor((int) x, (int) y, (int) (x + width), (int) (y + height));
    }

    public void disableScissor() {
        if (!scissorStack.isEmpty()) scissorStack.remove(scissorStack.size() - 1);
        if (graphics != null) graphics.disableScissor();
    }
}

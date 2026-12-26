package com.lowdragmc.lowdraglib2.gui.ui.style;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import net.minecraft.network.chat.Component;

import java.util.Arrays;

public class Style {
    public IGuiTexture backgroundTexture;
    public IGuiTexture overlayTexture;
    public Component[] tooltips = new Component[0];
    public int zIndex;
    public boolean overflowVisible;

    public Style backgroundTexture(IGuiTexture texture) { this.backgroundTexture = texture; return this; }
    public Style overlayTexture(IGuiTexture texture) { this.overlayTexture = texture; return this; }
    public Style background(IGuiTexture texture) { this.backgroundTexture = texture; return this; }
    public Style overlay(IGuiTexture texture) { this.overlayTexture = texture; return this; }
    public Style tooltips(Component... tooltips) { this.tooltips = tooltips == null ? new Component[0] : tooltips; return this; }
    public Style tooltips(java.util.List<Component> tooltips) { this.tooltips = tooltips == null ? new Component[0] : tooltips.toArray(new Component[0]); return this; }
    public Style zIndex(int zIndex) { this.zIndex = zIndex; return this; }
    public Style overflowVisible(boolean overflowVisible) { this.overflowVisible = overflowVisible; return this; }
    public Style border(IGuiTexture texture) { return this; }
    public Style border(int color) { return this; }
    public Style padding(int padding) { return this; }
}

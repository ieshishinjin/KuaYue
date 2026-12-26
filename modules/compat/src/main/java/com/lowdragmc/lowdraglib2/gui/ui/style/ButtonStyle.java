package com.lowdragmc.lowdraglib2.gui.ui.style;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;

public class ButtonStyle {
    public IGuiTexture baseTexture;
    public IGuiTexture hoverTexture;
    public IGuiTexture pressedTexture;
    public IGuiTexture disabledTexture;

    public ButtonStyle baseTexture(IGuiTexture texture) { this.baseTexture = texture; return this; }
    public ButtonStyle hoverTexture(IGuiTexture texture) { this.hoverTexture = texture; return this; }
    public ButtonStyle pressedTexture(IGuiTexture texture) { this.pressedTexture = texture; return this; }
    public ButtonStyle disabledTexture(IGuiTexture texture) { this.disabledTexture = texture; return this; }
}

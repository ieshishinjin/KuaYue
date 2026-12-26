package com.lowdragmc.lowdraglib2.gui.texture;

import net.minecraft.resources.ResourceLocation;

public final class Icons {
    private Icons() {}

    public static final IGuiTexture EDIT_ON = icon("edit_on");
    public static final IGuiTexture EYE = icon("eye");
    public static final IGuiTexture WINDOW_MAXIMIZE = icon("window_maximize");
    public static final IGuiTexture WINDOW_RESTORE = icon("window_restore");

    public static IGuiTexture icon(String name) {
        return SpriteTexture.of(new ResourceLocation("lowdraglib2", "textures/gui/icons/" + name + ".png"));
    }
}

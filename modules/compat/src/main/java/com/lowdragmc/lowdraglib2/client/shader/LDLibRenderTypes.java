package com.lowdragmc.lowdraglib2.client.shader;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public final class LDLibRenderTypes {
    private LDLibRenderTypes() {}

    public static RenderType guiTexture(ResourceLocation texture) {
        return RenderType.gui();
    }
}

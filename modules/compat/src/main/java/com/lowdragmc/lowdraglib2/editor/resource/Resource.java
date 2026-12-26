package com.lowdragmc.lowdraglib2.editor.resource;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.Tag;

public abstract class Resource<T> {
    protected int defaultUIWidth = 86;
    private ResourceInstance<T> resourceInstance;

    public int getDefaultUIWidth() { return defaultUIWidth; }
    protected void setDefaultUIWidth(int defaultUIWidth) { this.defaultUIWidth = defaultUIWidth; }

    public String getName() { return getClass().getSimpleName(); }
    public IGuiTexture getIcon() { return new ColorRectTexture(0xFFFFFFFF); }

    public Tag serializeResource(T value, HolderLookup.Provider lookups) { return null; }
    public T deserializeResource(Tag tag, HolderLookup.Provider lookups) { return null; }

    protected abstract ResourceInstance<T> createResourceInstance();

    public ResourceInstance<T> getResourceInstance() {
        if (resourceInstance == null) resourceInstance = createResourceInstance();
        return resourceInstance;
    }
}

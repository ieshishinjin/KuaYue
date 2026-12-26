package com.lowdragmc.lowdraglib2.editor.resource;

public abstract class ResourceInstance<T> {
    protected final Resource<T> resource;

    public ResourceInstance(Resource<T> resource) { this.resource = resource; }

    protected abstract void loadResource();
    protected abstract void saveResource();
    public void clearCache() {}
}

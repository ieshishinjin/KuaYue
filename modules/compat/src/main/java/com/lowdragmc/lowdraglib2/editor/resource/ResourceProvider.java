package com.lowdragmc.lowdraglib2.editor.resource;

import java.util.Collection;

public interface ResourceProvider<T> {
    T getResource(IResourcePath key);
    ResourceInstance<T> getResourceInstance();
    Collection<T> getContents();
    IResourcePath createSubPath(String path);
}

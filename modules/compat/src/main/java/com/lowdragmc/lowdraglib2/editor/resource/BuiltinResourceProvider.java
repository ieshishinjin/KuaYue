package com.lowdragmc.lowdraglib2.editor.resource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BuiltinResourceProvider<T> implements ResourceProvider<T> {
    private final String namespace;
    private final ResourceInstance<T> resourceInstance;
    private final Map<IResourcePath, T> resources = new LinkedHashMap<>();

    public BuiltinResourceProvider(String namespace, ResourceInstance<T> resourceInstance) {
        this.namespace = namespace;
        this.resourceInstance = resourceInstance;
    }

    public String getNamespace() { return namespace; }

    @Override
    public T getResource(IResourcePath key) { return resources.get(key); }

    @Override
    public ResourceInstance<T> getResourceInstance() { return resourceInstance; }

    @Override
    public Collection<T> getContents() { return resources.values(); }

    public void addResource(IResourcePath key, T value) {
        if (key != null) resources.put(key, value);
    }

    public void addResource(String path, T value) {
        addResource(createSubPath(path), value);
    }

    @Override
    public IResourcePath createSubPath(String path) {
        return new Path(path);
    }

    private record Path(String path) implements IResourcePath {
        @Override
        public String getPath() { return path; }
        @Override
        public String toString() { return path; }
        @Override
        public boolean equals(Object o) { return o instanceof IResourcePath other && path.equals(other.getPath()); }
        @Override
        public int hashCode() { return path.hashCode(); }
    }
}

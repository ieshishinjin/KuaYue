package com.lowdragmc.lowdraglib2.nodegraphtookit.api.graph;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.node.Node;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.graph.CustomGraphModelImpl;

import java.util.List;

public abstract class Graph {
    public CustomGraphModelImpl graphModel;

    protected CustomGraphModelImpl createGraphModel() {
        return new CustomGraphModelImpl(this);
    }

    public List<Class<? extends Node>> getSupportNodes() {
        return List.of();
    }

    public CustomGraphModelImpl getGraphModel() {
        if (graphModel == null) graphModel = createGraphModel();
        return graphModel;
    }
}

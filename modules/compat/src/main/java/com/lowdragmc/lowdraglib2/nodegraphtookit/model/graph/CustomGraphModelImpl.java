package com.lowdragmc.lowdraglib2.nodegraphtookit.model.graph;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.graph.Graph;
import com.lowdragmc.lowdraglib2.nodegraphtookit.api.node.Node;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.CustomNodeModelImpl;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.NodeModel;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.PortModel;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.WireModel;
import org.joml.Vector2f;

import java.util.ArrayList;
import java.util.List;

public class CustomGraphModelImpl {
    protected final Graph graph;
    protected final List<NodeModel> nodeModels = new ArrayList<>();
    protected final List<WireModel> wireModels = new ArrayList<>();

    public CustomGraphModelImpl(Graph graph) {
        this.graph = graph;
    }

    public Graph getGraph() { return graph; }

    public NodeModel createNodeModel(Node node, Vector2f position) {
        NodeModel model = new CustomNodeModelImpl(node, position);
        nodeModels.add(model);
        return model;
    }

    public WireModel createWire(PortModel from, PortModel to) {
        WireModel wire = new WireModel(from, to);
        wireModels.add(wire);
        return wire;
    }

    public List<NodeModel> getNodeModels() { return nodeModels; }
    public List<WireModel> getWireModels() { return wireModels; }

    public boolean isCompatiblePort(PortModel a, PortModel b) {
        return a != null && b != null && a.getDirection() != b.getDirection();
    }
}

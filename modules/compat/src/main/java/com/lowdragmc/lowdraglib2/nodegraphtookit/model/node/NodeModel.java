package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.node.Node;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.Capabilities;
import org.joml.Vector2f;

import java.util.EnumMap;
import java.util.Map;

public class NodeModel extends PortNodeModel {
    protected Node node;
    protected Vector2f position = new Vector2f();
    protected final Map<Capabilities, Boolean> capabilities = new EnumMap<>(Capabilities.class);

    public NodeModel() {}

    public NodeModel(Node node, Vector2f position) {
        this.node = node;
        this.position = position == null ? new Vector2f() : new Vector2f(position);
        if (node != null) node.setNodeModel(this);
    }

    public Node getNode() { return node; }
    public Vector2f getPosition() { return position; }
    public void setPosition(Vector2f position) { this.position = position == null ? new Vector2f() : new Vector2f(position); }
    public void setCapability(Capabilities capability, boolean value) { capabilities.put(capability, value); }
    public boolean hasCapability(Capabilities capability) { return !Boolean.FALSE.equals(capabilities.get(capability)); }
}

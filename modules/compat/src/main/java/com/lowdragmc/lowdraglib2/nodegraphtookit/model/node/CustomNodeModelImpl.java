package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.node.Node;
import org.joml.Vector2f;

public class CustomNodeModelImpl extends NodeModel {
    public CustomNodeModelImpl() {}

    public CustomNodeModelImpl(Node node, Vector2f position) {
        super(node, position);
    }
}

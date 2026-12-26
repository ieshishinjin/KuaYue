package com.lowdragmc.lowdraglib2.nodegraphtookit.api.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.definition.IPortDefinitionContext;
import net.minecraft.network.chat.Component;

public abstract class Node {
    private Object nodeModel;

    public Component getDisplayName() { return Component.empty(); }

    public abstract void onDefinePorts(IPortDefinitionContext context);

    public Object getNodeModel() { return nodeModel; }
    public void setNodeModel(Object nodeModel) { this.nodeModel = nodeModel; }
}

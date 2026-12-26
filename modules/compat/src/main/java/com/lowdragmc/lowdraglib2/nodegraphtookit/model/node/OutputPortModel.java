package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.port.PortDirection;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.definition.IPortDefinitionContext;
import net.minecraft.network.chat.Component;

public class OutputPortModel extends PortModel {
    public OutputPortModel() { this.direction = PortDirection.OUTPUT; }
    public OutputPortModel(PortNodeModel nodeModel, String portId) {
        super(nodeModel, portId, PortDirection.OUTPUT);
    }
}

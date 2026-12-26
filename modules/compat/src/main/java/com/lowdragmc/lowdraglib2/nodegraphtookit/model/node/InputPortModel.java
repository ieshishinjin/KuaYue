package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.port.PortDirection;

public class InputPortModel extends PortModel {
    public InputPortModel() { this.direction = PortDirection.INPUT; }
    public InputPortModel(PortNodeModel nodeModel, String portId) {
        super(nodeModel, portId, PortDirection.INPUT);
    }
}

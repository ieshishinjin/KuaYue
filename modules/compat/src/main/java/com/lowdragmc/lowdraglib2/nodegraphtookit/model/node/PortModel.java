package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.port.PortDirection;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.Model;
import net.minecraft.network.chat.Component;

public class PortModel extends Model {
    protected PortNodeModel nodeModel;
    protected String portId = "";
    protected PortDirection direction = PortDirection.INPUT;
    protected Component title = Component.empty();

    public PortModel() {}

    public PortModel(PortNodeModel nodeModel, String portId, PortDirection direction) {
        this.nodeModel = nodeModel;
        this.portId = portId;
        this.direction = direction;
    }

    public PortDirection getDirection() { return direction; }
    public PortNodeModel getNodeModel() { return nodeModel; }
    public String getPortId() { return portId; }
    public PortModel setTitle(Component title) { this.title = title; return this; }
    public Component getTitle() { return title; }
}

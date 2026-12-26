package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

public class WireModel {
    protected PortModel fromPort;
    protected PortModel toPort;

    public WireModel() {}

    public WireModel(PortModel fromPort, PortModel toPort) {
        this.fromPort = fromPort;
        this.toPort = toPort;
    }

    public PortModel getFromPort() { return fromPort; }
    public PortModel getToPort() { return toPort; }
}

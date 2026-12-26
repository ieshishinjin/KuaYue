package com.lowdragmc.lowdraglib2.nodegraphtookit.gui.node;

import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import com.lowdragmc.lowdraglib2.nodegraphtookit.gui.ModelElement;

public class PortElement extends ModelElement {
    public static class Connector {
        private final Label name = new Label();
        public Label getName() { return name; }
    }

    private final Connector connector = new Connector();

    public PortElement() {}

    public Connector getConnector() { return connector; }
}

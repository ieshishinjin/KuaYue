package com.lowdragmc.lowdraglib2.nodegraphtookit.gui.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.gui.ModelElement;
import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import net.minecraft.network.chat.Component;

public class NodeElement extends ModelElement {
    protected boolean active = true;

    private final Label nodeTitle = new Label();
    public Label getNodeTittle() { return nodeTitle; }

    public NodeElement setActive(boolean active) { this.active = active; return this; }
    public boolean isActive() { return active; }
}

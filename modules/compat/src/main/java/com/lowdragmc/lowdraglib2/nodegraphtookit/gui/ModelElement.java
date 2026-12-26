package com.lowdragmc.lowdraglib2.nodegraphtookit.gui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.Model;

public class ModelElement extends UIElement {
    protected Model model;

    public Model getModel() { return model; }
    public void setModel(Model model) { this.model = model; }
}

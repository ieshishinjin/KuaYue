package com.lowdragmc.lowdraglib2.nodegraphtookit.gui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.util.TreeBuilder;
import com.lowdragmc.lowdraglib2.nodegraphtookit.api.graph.Graph;
import com.lowdragmc.lowdraglib2.nodegraphtookit.gui.node.NodeElement;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.Model;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.graph.CustomGraphModelImpl;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.NodeModel;

import java.util.LinkedHashSet;
import java.util.Set;

public class GraphView extends UIElement {
    public final com.lowdragmc.lowdraglib2.gui.ui.elements.GraphView graphView =
            new com.lowdragmc.lowdraglib2.gui.ui.elements.GraphView();
    public final UIElement header = new UIElement();
    protected Graph graph;
    protected final Set<Model> selected = new LinkedHashSet<>();
    private boolean wireDragging;

    public GraphView() {
        super();
        addChild(header);
        addChild(graphView);
    }

    protected void initPanels() {}

    protected TreeBuilder.Menu createMenu(float x, float y) {
        return TreeBuilder.Menu.start();
    }

    public Graph getGraph() { return graph; }

    public void loadGraph(Graph graph) {
        this.graph = graph;
        selected.clear();
    }

    public void clearGraph() {
        this.graph = null;
        selected.clear();
    }

    public CustomGraphModelImpl getGraphModel() {
        return graph == null ? null : graph.getGraphModel();
    }

    public ModelElement createAndAddModelElement(Model model) {
        ModelElement element = model instanceof NodeModel ? new NodeElement() : new ModelElement();
        element.setModel(model);
        graphView.contentRoot.addChild(element);
        return element;
    }

    public ModelElement getModelElement(Model model) {
        for (UIElement child : graphView.contentRoot.getChildren()) {
            if (child instanceof ModelElement element && element.getModel() == model) return element;
        }
        return null;
    }

    public final ModelElement getModelElement(Object model) {
        return model instanceof Model m ? getModelElement(m) : null;
    }

    public Set<Model> getSelected() { return selected; }

    public void clearAllSelected() { selected.clear(); }

    public void addSelected(Model model) {
        if (model != null) selected.add(model);
    }

    public void deleteSelectedElements() {
        selected.clear();
    }

    public boolean isWireDragging() { return wireDragging; }

    public void setWireDragging(boolean wireDragging) { this.wireDragging = wireDragging; }

    public void screenTick() {}

    public void sync() {}

    public float getScale() { return graphView.getScale(); }
    public float getOffsetX() { return graphView.getOffsetX(); }
    public float getOffsetY() { return graphView.getOffsetY(); }

    public float getContentWidth() { return graphView.getContentWidth(); }
    public float getContentHeight() { return graphView.getContentHeight(); }

    public void fitGraph(float minX, float minY, float maxX, float maxY, float padding) {
        graphView.fit(minX, minY, maxX - minX, maxY - minY, padding);
    }

    public void fitGraphChildren(float padding) {}
}

package com.lowdragmc.lowdraglib2.gui.util;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class TreeList<T> extends UIElement {
    public T root;
    public boolean staticTree;
    public boolean doubleClickToExpand = true;
    public boolean flattenRoot;
    public Function<T, UIElement> nodeUISupplier;
    public BiConsumer<T, UIElement> onNodeUICreated;
    public final Set<T> expandedNodes = new LinkedHashSet<>();
    public final Map<T, UIElement> nodeUIs = new LinkedHashMap<>();

    public TreeList() {}

    public TreeList setStaticTree(boolean staticTree) { this.staticTree = staticTree; return this; }
    public TreeList setDoubleClickToExpand(boolean doubleClickToExpand) { this.doubleClickToExpand = doubleClickToExpand; return this; }
    public TreeList setFlattenRoot(boolean flattenRoot) { this.flattenRoot = flattenRoot; return this; }
    public TreeList setNodeUISupplier(Function<T, UIElement> supplier) { this.nodeUISupplier = supplier; return this; }
    public TreeList setOnNodeUICreated(BiConsumer<T, UIElement> consumer) { this.onNodeUICreated = consumer; return this; }
    public TreeList setRoot(T root) { this.root = root; return this; }
    public T getRoot() { return root; }
    public void expandNode(T node) { expandedNodes.add(node); }
    public void collapseNode(T node) { expandedNodes.remove(node); }
    public boolean isNodeExpanded(T node) { return expandedNodes.contains(node); }
    public void onNodeClicked(UIEvent e, T node) {}
    protected void addNodeUI(T node, int index) {
        if (nodeUISupplier == null) return;
        UIElement element = nodeUISupplier.apply(node);
        if (element != null) {
            if (onNodeUICreated != null) onNodeUICreated.accept(node, element);
            nodeUIs.put(node, element);
            addChild(element);
        }
    }
    public void reload() {}
}

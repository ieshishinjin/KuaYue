package com.lowdragmc.lowdraglib2.gui.util;

import java.util.ArrayList;
import java.util.List;

public class TreeNode<T, S> {
    public T key;
    public S value;
    public TreeNode<T, S> parent;
    public final List<TreeNode<T, S>> children = new ArrayList<>();

    public TreeNode(T key) { this.key = key; }

    public TreeNode(T key, S value) {
        this.key = key;
        this.value = value;
    }

    public TreeNode<T, S> addChild(TreeNode<T, S> child) {
        if (child != null && !children.contains(child)) {
            child.parent = this;
            children.add(child);
        }
        return this;
    }

    public TreeNode<T, S> addChild(T key) {
        return addChild(new TreeNode<>(key));
    }

    public TreeNode<T, S> createChild(T key) {
        TreeNode<T, S> child = new TreeNode<>(key);
        addChild(child);
        return child;
    }

    public TreeNode<T, S> removeChild(TreeNode<T, S> child) {
        if (child != null && children.remove(child)) child.parent = null;
        return this;
    }

    public T getKey() { return key; }
    public S getValue() { return value; }
    public List<TreeNode<T, S>> getChildren() { return children; }
    public TreeNode<T, S> getParent() { return parent; }
    public boolean isLeaf() { return children.isEmpty(); }
    public int getDimension() {
        int dimension = 0;
        TreeNode<T, S> node = parent;
        while (node != null) { dimension++; node = node.parent; }
        return dimension;
    }
}

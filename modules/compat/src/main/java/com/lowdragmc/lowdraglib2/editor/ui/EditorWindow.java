package com.lowdragmc.lowdraglib2.editor.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

import java.util.function.Supplier;

public class EditorWindow extends UIElement {
    private final Supplier<? extends UIElement> factory;
    private UIElement editor;

    public EditorWindow(Supplier<? extends UIElement> factory) {
        this.factory = factory;
        if (factory != null) {
            editor = factory.get();
            if (editor != null) addChild(editor);
        }
    }

    public UIElement getEditor() { return editor; }
}

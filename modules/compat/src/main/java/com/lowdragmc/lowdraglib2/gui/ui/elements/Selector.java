package com.lowdragmc.lowdraglib2.gui.ui.elements;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.style.SelectorStyle;
import com.lowdragmc.lowdraglib2.gui.ui.utils.UIElementProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Selector<T> extends UIElement {
    public final Dialog dialog = new Dialog();
    public final List<T> candidates = new ArrayList<>();
    public T selected;
    private Consumer<T> onValueChanged;
    public final SelectorStyle selectorStyle = new SelectorStyle();
    public final UIElement buttonIcon = new UIElement();
    private boolean open;

    public Selector() {}

    public Selector<T> setCandidates(List<T> candidates) {
        this.candidates.clear();
        if (candidates != null) this.candidates.addAll(candidates);
        return this;
    }

    public List<T> getCandidates() { return candidates; }

    public Selector<T> setSelected(T selected, boolean notify) {
        this.selected = selected;
        if (notify && onValueChanged != null) onValueChanged.accept(selected);
        return this;
    }

    public T getSelected() { return selected; }
    public T getValue() { return selected; }

    public Selector<T> setOnValueChanged(Consumer<T> listener) {
        this.onValueChanged = listener;
        return this;
    }

    public Selector<T> selectorStyle(Consumer<SelectorStyle> consumer) {
        if (consumer != null) consumer.accept(selectorStyle);
        return this;
    }

    public Selector<T> setCandidateUIProvider(UIElementProvider<T> provider) {
        return this;
    }

    public boolean isOpen() { return open; }

    public void show() {
        open = true;
        dialog.show();
    }

    public void hide() {
        open = false;
        dialog.close();
    }
}

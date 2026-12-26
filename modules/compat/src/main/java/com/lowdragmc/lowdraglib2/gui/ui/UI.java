package com.lowdragmc.lowdraglib2.gui.ui;

import com.lowdragmc.lowdraglib2.math.Size;
import com.lowdragmc.lowdraglib2.gui.ui.style.Stylesheet;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class UI {
    public UIElement rootElement;
    public List<Stylesheet> stylesheets = new ArrayList<>();
    public Function<Size, Size> size;
    public Function<Size, Size> dynamicSize;

    public UI(UIElement rootElement, List<Stylesheet> stylesheets, Function<Size, Size> size) {
        this.rootElement = rootElement;
        this.stylesheets = stylesheets == null ? new ArrayList<>() : new ArrayList<>(stylesheets);
        this.size = size == null ? s -> s : size;
        this.dynamicSize = size;
    }

    public static UI empty() {
        return new UI(new UIElement(), List.of(), size -> size);
    }

    public static UI of(UIElement rootElement) {
        return new UI(rootElement, List.of(), size -> size);
    }

    public static UI of(UIElement rootElement, String stylesheet) {
        return new UI(rootElement, List.of(com.lowdragmc.lowdraglib2.gui.ui.style.StylesheetManager.INSTANCE.getStylesheetSafe(stylesheet)), size -> size);
    }

    public static UI of(UIElement rootElement, Stylesheet stylesheet) {
        return new UI(rootElement, stylesheet == null ? List.of() : List.of(stylesheet), size -> size);
    }

    public static UI of(UIElement rootElement, List<Stylesheet> stylesheets) {
        return new UI(rootElement, stylesheets, size -> size);
    }

    public static UI of(UIElement rootElement, List<Stylesheet> stylesheets, Function<Size, Size> size) {
        return new UI(rootElement, stylesheets, size);
    }
}

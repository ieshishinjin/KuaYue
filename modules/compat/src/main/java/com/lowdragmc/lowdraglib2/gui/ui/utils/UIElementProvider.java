package com.lowdragmc.lowdraglib2.gui.ui.utils;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;

import java.util.function.Function;

@FunctionalInterface
public interface UIElementProvider<T> {
    UIElement create(T value);

    static <T> UIElementProvider<T> text(Function<T, ?> text) {
        return value -> {
            Object result = text.apply(value);
            return new com.lowdragmc.lowdraglib2.gui.ui.elements.Label().setText(
                    result instanceof net.minecraft.network.chat.Component c
                            ? c
                            : net.minecraft.network.chat.Component.literal(String.valueOf(result)));
        };
    }
}

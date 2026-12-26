package com.lowdragmc.lowdraglib2.gui.ui.event;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import net.minecraft.client.gui.screens.Screen;

public class UIEvent {
    public UIElement target;
    public UIElement currentTarget;
    public Object type;
    public int button;
    public float x, y;
    public float deltaX, deltaY;
    public int keyCode, scanCode, modifiers;
    public char character;
    public char codePoint;
    public boolean hasHandler;
    public DragHandler dragHandler = new DragHandler();
    private boolean propagationStopped;
    private boolean immediatePropagationStopped;
    private boolean canceled;

    public void stopPropagation() { propagationStopped = true; }
    public void stopImmediatePropagation() { immediatePropagationStopped = true; propagationStopped = true; }
    public boolean isPropagationStopped() { return propagationStopped; }
    public boolean isImmediatePropagationStopped() { return immediatePropagationStopped; }
    public void setCanceled(boolean canceled) { this.canceled = canceled; }
    public boolean isCanceled() { return canceled; }

    public boolean isShiftDown() {
        return (modifiers & 1) != 0 || Screen.hasShiftDown();
    }

    public boolean isCtrlDown() {
        return (modifiers & 2) != 0 || Screen.hasControlDown();
    }

    public static class DragHandler {
        public Object draggingObject;
        public Object source;
        public float startX, startY;
    }
}

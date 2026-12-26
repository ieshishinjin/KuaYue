package com.lowdragmc.lowdraglib2.gui.ui;

import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.math.Size;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;

public class ModularUI {
    public final UI ui;
    public final SyncManager syncManager = new SyncManager();
    private UIElement focusedElement;
    private double lastMouseX, lastMouseY;
    private final DragHandler dragHandler = new DragHandler();

    public int getScreenWidth() { return width; }
    public int getScreenHeight() { return height; }
    public double getLastMouseX() { return lastMouseX; }
    public double getLastMouseY() { return lastMouseY; }
    public DragHandler getDragHandler() { return dragHandler; }

    public static class DragHandler {
        private boolean dragging;
        public boolean isDragging() { return dragging; }
        public void setDragging(boolean dragging) { this.dragging = dragging; }
    }
    private final Widget widget = new Widget(this);
    private Screen screen;
    private boolean tickWhileRendering = true;
    private boolean shouldCloseOnEsc = true;
    private boolean shouldCloseOnKeyInventory = true;
    private boolean allowDebugMode = true;
    private int width = 176, height = 166;

    public ModularUI(UI ui) {
        this.ui = ui == null ? UI.of(new UIElement()) : ui;
        if (this.ui.rootElement != null) this.ui.rootElement.setModularUI(this);
    }

    public UIElement getFocusedElement() { return focusedElement; }

    public void setFocusedElement(UIElement element) { this.focusedElement = element; }

    public static class SyncManager {
        public void registerSyncValue(com.lowdragmc.lowdraglib2.gui.sync.SyncValue<?> value) {}
    }

    public static ModularUI of(UI ui) {
        return new ModularUI(ui);
    }

    public static ModularUI of(UI ui, Player player) {
        return new ModularUI(ui);
    }

    public Widget getWidget() { return widget; }

    public Screen getScreen() { return screen; }

    public ModularUI setScreen(Screen screen) {
        this.screen = screen;
        return this;
    }

    public ModularUI setScreenAndInit(Screen screen) {
        this.screen = screen;
        return this;
    }

    public ModularUI init(int width, int height) {
        this.width = width;
        this.height = height;
        if (ui != null && ui.rootElement != null && (ui.rootElement.getSizeWidth() <= 0 || ui.rootElement.getSizeHeight() <= 0)) {
            ui.rootElement.setSize(width, height);
        }
        return this;
    }

    public void tick() {
        if (ui != null && ui.rootElement != null) {
            UIEvent event = new UIEvent();
            event.type = UIEvents.TICK;
            event.target = ui.rootElement;
            ui.rootElement.dispatchEvent(event);
        }
    }

    public void clearFocus() {}

    public void onRemoved() {}

    public ModularUI setTickWhileRending(boolean tickWhileRendering) {
        this.tickWhileRendering = tickWhileRendering;
        return this;
    }

    public ModularUI shouldCloseOnEsc(boolean shouldCloseOnEsc) {
        this.shouldCloseOnEsc = shouldCloseOnEsc;
        return this;
    }

    public boolean shouldCloseOnEsc() { return shouldCloseOnEsc; }

    public ModularUI shouldCloseOnKeyInventory(boolean shouldCloseOnKeyInventory) {
        this.shouldCloseOnKeyInventory = shouldCloseOnKeyInventory;
        return this;
    }

    public ModularUI setAllowDebugMode(boolean allowDebugMode) {
        this.allowDebugMode = allowDebugMode;
        return this;
    }

    public boolean isShouldCloseOnEsc() { return shouldCloseOnEsc; }
    public boolean isShouldCloseOnKeyInventory() { return shouldCloseOnKeyInventory; }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (ui == null || ui.rootElement == null) return;
        int logicalWidth = width, logicalHeight = height;
        if (ui.size != null) {
            Size scaled = ui.size.apply(new Size(width, height));
            if (scaled != null) {
                logicalWidth = Math.max(1, (int) scaled.width);
                logicalHeight = Math.max(1, (int) scaled.height);
            }
        }
        if (ui.rootElement.getSizeWidth() <= 0) ui.rootElement.setSize(logicalWidth, logicalHeight);
        GUIContext context = GUIContext.of(this, graphics, mouseX, mouseY, partialTick);
        int guiWidth = graphics.guiWidth(), guiHeight = graphics.guiHeight();
        float scaleX = logicalWidth == 0 ? 1 : (float) guiWidth / logicalWidth;
        float scaleY = logicalHeight == 0 ? 1 : (float) guiHeight / logicalHeight;
        graphics.pose().pushPose();
        graphics.pose().translate(guiWidth / 2f, guiHeight / 2f, 0);
        graphics.pose().scale(scaleX, scaleY, 1);
        graphics.pose().translate(-logicalWidth / 2f, -logicalHeight / 2f, 0);
        try {
            ui.rootElement.draw(context);
        } finally {
            graphics.pose().popPose();
        }
        if (tickWhileRendering) tick();
    }

    public void mouseMoved(double mouseX, double mouseY) {
        lastMouseX = mouseX;
        lastMouseY = mouseY;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        lastMouseX = mouseX;
        lastMouseY = mouseY;
        if (ui == null || ui.rootElement == null) return false;
        return dispatchMouse(mouseX, mouseY, button, UIEvents.CLICK, UIEvents.MOUSE_DOWN);
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragHandler.setDragging(false);
        lastMouseX = mouseX;
        lastMouseY = mouseY;
        if (ui == null || ui.rootElement == null) return false;
        return dispatchMouse(mouseX, mouseY, button, UIEvents.MOUSE_UP);
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        dragHandler.setDragging(true);
        lastMouseX = mouseX;
        lastMouseY = mouseY;
        if (ui == null || ui.rootElement == null) return false;
        return dispatchMouse(mouseX, mouseY, button, UIEvents.MOUSE_MOVE);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (ui == null || ui.rootElement == null) return false;
        UIEvent event = new UIEvent();
        event.type = UIEvents.MOUSE_WHEEL;
        event.x = (float) mouseX;
        event.y = (float) mouseY;
        event.deltaY = (float) scrollY;
        event.target = ui.rootElement;
        ui.rootElement.dispatchEvent(event);
        return event.isCanceled();
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return false;
    }

    public boolean charTyped(char codePoint, int modifiers) {
        return false;
    }

    private boolean dispatchMouse(double mouseX, double mouseY, int button, String... types) {
        boolean consumed = false;
        for (String type : types) {
            UIEvent event = new UIEvent();
            event.type = type;
            event.x = (float) mouseX;
            event.y = (float) mouseY;
            event.button = button;
            event.target = ui.rootElement;
            ui.rootElement.dispatchEvent(event);
            consumed |= event.isCanceled();
        }
        return consumed;
    }
}

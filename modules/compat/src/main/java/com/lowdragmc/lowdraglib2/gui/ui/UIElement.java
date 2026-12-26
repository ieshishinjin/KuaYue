package com.lowdragmc.lowdraglib2.gui.ui;

import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.gui.sync.rpc.RPCEventBuilder;
import com.lowdragmc.lowdraglib2.gui.ui.style.ButtonStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.ScrollerStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.SelectorStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.Style;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextFieldStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.TextStyle;
import com.lowdragmc.lowdraglib2.gui.ui.style.ToggleStyle;
import net.minecraft.network.chat.Component;
import org.joml.Vector2f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class UIElement {
    public UIElement parent;
    private final List<UIElement> children = new ArrayList<>();
    private final List<String> classes = new ArrayList<>();
    private final Map<String, List<Consumer<UIEvent>>> listeners = new LinkedHashMap<>();
    private final List<UIElement> removedChildren = new ArrayList<>();
    private ModularUI modularUI;
    private boolean focusable;
    private boolean focused;
    private boolean elementActive = true;
    private static final ThreadLocal<Boolean> BUTTON_ICON_INIT = ThreadLocal.withInitial(() -> false);
    public UIElement buttonIcon;
    private String id = "";
    private float positionX, positionY, sizeWidth, sizeHeight;
    private boolean visible = true;
    private boolean allowHitTest = true;
    public final Style style = new Style();
    protected final TextStyle textStyle = new TextStyle();
    protected final ButtonStyle buttonStyle = new ButtonStyle();
    protected final TextFieldStyle textFieldStyle = new TextFieldStyle();
    protected final ScrollerStyle scrollerStyle = new ScrollerStyle();
    protected final SelectorStyle selectorStyle = new SelectorStyle();
    protected final ToggleStyle toggleStyle = new ToggleStyle();

    public UIElement() {
        if (!BUTTON_ICON_INIT.get()) {
            BUTTON_ICON_INIT.set(true);
            try {
                buttonIcon = new UIElement();
            } finally {
                BUTTON_ICON_INIT.set(false);
            }
        }
    }

    private final Layout elementLayout = new Layout(this);

    public UIElement layout(Consumer<Layout> consumer) {
        if (consumer != null) consumer.accept(elementLayout);
        return this;
    }

    public Layout getLayout() { return elementLayout; }

    public UIElement setOverflowVisible(boolean overflowVisible) {
        this.style.overflowVisible = overflowVisible;
        return this;
    }

    public UIElement removeSelf() {
        if (parent != null) parent.removeChild(this);
        return this;
    }

    public UIElement style(Consumer<Style> consumer) {
        if (consumer != null) consumer.accept(style);
        return this;
    }

    public Style getStyle() { return style; }

    public UIElement addClass(String... names) {
        if (names != null) for (String name : names) if (name != null && !classes.contains(name)) classes.add(name);
        return this;
    }

    public UIElement removeClass(String... names) {
        if (names != null) for (String name : names) classes.remove(name);
        return this;
    }

    public boolean hasClass(String name) { return classes.contains(name); }

    public UIElement setId(String id) { this.id = id == null ? "" : id; return this; }
    public String getId() { return id; }

    public UIElement addChild(UIElement child) {
        if (child != null) {
            if (child.parent != null && child.parent != this) child.parent.removeChild(child);
            child.parent = this;
            if (child.modularUI == null) child.setModularUI(modularUI);
            children.add(child);
        }
        return this;
    }

    public UIElement addChildAt(UIElement child, int index) {
        if (child != null) {
            if (child.parent != null && child.parent != this) child.parent.removeChild(child);
            child.parent = this;
            if (child.modularUI == null) child.setModularUI(modularUI);
            int clamped = Math.max(0, Math.min(index, children.size()));
            children.add(clamped, child);
        }
        return this;
    }

    public ModularUI getModularUI() { return modularUI; }

    public void setModularUI(ModularUI modularUI) {
        this.modularUI = modularUI;
        for (UIElement child : children) child.setModularUI(modularUI);
    }

    public UIElement setFocusable(boolean focusable) { this.focusable = focusable; return this; }
    public boolean isFocusable() { return focusable; }
    public UIElement focus() {
        this.focused = true;
        if (modularUI != null) modularUI.setFocusedElement(this);
        return this;
    }
    public void blur() { this.focused = false; }
    public boolean isFocused() { return focused; }
    public boolean isActive() { return elementActive; }
    public UIElement setActive(boolean active) { this.elementActive = active; return this; }
    public void screenTick() {}
    public boolean isHover() { return false; }
    public boolean isSelfOrChildHover() { return false; }
    public boolean isMouseDown(int button) { return false; }
    public void serverTick() {}
    public void drawInBackground(GUIContext context) { draw(context); }
    public org.joml.Vector2f worldToLocalLayoutOffset(org.joml.Vector2f world) { return worldToLocal(world); }
    public float getContentX() { return positionX; }
    public float getContentY() { return positionY; }
    public float getContentWidth() { return sizeWidth; }
    public float getContentHeight() { return sizeHeight; }
    public float getContainerHeight() { return sizeHeight; }
    public UIElement stopInteractionEventsPropagation() { return this; }
    public <T> RPCEventEmitter<T> addRPCEvent(RPCEventBuilder<T> action) { return new RPCEventEmitter<>(); }
    public UIElement transform(java.util.function.Consumer<com.lowdragmc.lowdraglib2.gui.ui.Transform> transform) {
        if (transform != null) transform.accept(new com.lowdragmc.lowdraglib2.gui.ui.Transform());
        return this;
    }

    public UIElement addChildren(UIElement... children) {
        if (children != null) for (UIElement child : children) addChild(child);
        return this;
    }

    public UIElement addChildren(Collection<? extends UIElement> children) {
        if (children != null) for (UIElement child : children) addChild(child);
        return this;
    }

    public UIElement removeChild(UIElement child) {
        if (child != null && children.remove(child)) {
            child.parent = null;
            child.onRemoved();
        }
        return this;
    }

    public UIElement removeChildren(Collection<? extends UIElement> children) {
        if (children != null) for (UIElement child : new ArrayList<>(children)) removeChild(child);
        return this;
    }

    public UIElement clearChildren() {
        for (UIElement child : new ArrayList<>(children)) {
            child.parent = null;
            child.onRemoved();
        }
        children.clear();
        return this;
    }

    public UIElement clearAllChildren() { return clearChildren(); }

    public ChildrenList getChildren() { return new ChildrenList(children); }

    public static final class ChildrenList extends java.util.ArrayList<UIElement> {
        public ChildrenList(java.util.Collection<? extends UIElement> source) { super(source); }
        public UIElement getFirst() { return isEmpty() ? null : get(0); }
        public UIElement getLast() { return isEmpty() ? null : get(size() - 1); }
        public UIElement removeFirst() { return isEmpty() ? null : remove(0); }
        public UIElement removeLast() { return isEmpty() ? null : remove(size() - 1); }
    }

    public UIElement getParent() { return parent; }

    public UIElement setParent(UIElement parent) { this.parent = parent; return this; }

    public UIElement addEventListener(String event, Consumer<UIEvent> listener) {
        return addEventListener(event, listener, false);
    }

    public UIElement addEventListener(String event, Consumer<UIEvent> listener, boolean useCapture) {
        if (event == null || listener == null) return this;
        listeners.computeIfAbsent(event, ignored -> new ArrayList<>()).add(listener);
        return this;
    }

    public UIElement removeEventListener(String event, Consumer<UIEvent> listener) {
        List<Consumer<UIEvent>> list = listeners.get(event);
        if (list != null) list.remove(listener);
        return this;
    }

    public void dispatchEvent(UIEvent event) {
        if (event == null) return;
        event.currentTarget = this;
        if (event.target == null) event.target = this;
        List<Consumer<UIEvent>> list = listeners.get(event.type);
        if (list != null) {
            for (Consumer<UIEvent> listener : new ArrayList<>(list)) {
                listener.accept(event);
                if (event.isImmediatePropagationStopped()) break;
            }
        }
        if (!event.isPropagationStopped() && parent != null) parent.dispatchEvent(event);
    }

    public boolean dispatchEvent(String type, float mouseX, float mouseY, int button, float x, float y) {
        UIEvent event = new UIEvent();
        event.type = type;
        event.x = mouseX;
        event.y = mouseY;
        event.button = button;
        dispatchEvent(event);
        return event.isCanceled();
    }

    public UIElement setAllowHitTest(boolean allowHitTest) {
        this.allowHitTest = allowHitTest;
        return this;
    }

    public boolean isAllowHitTest() { return allowHitTest; }

    public UIElement setVisible(boolean visible) { this.visible = visible; return this; }

    public boolean isVisible() { return visible; }

    public UIElement setDisplay(boolean display) { this.visible = display; return this; }

    public boolean isDisplayed() { return visible; }

    public UIElement setPosition(float x, float y) { this.positionX = x; this.positionY = y; return this; }
    public UIElement setPositionX(float x) { this.positionX = x; return this; }
    public UIElement setPositionY(float y) { this.positionY = y; return this; }
    public UIElement setSize(float width, float height) { this.sizeWidth = width; this.sizeHeight = height; return this; }
    public UIElement setWidth(float width) { this.sizeWidth = width; return this; }
    public UIElement setHeight(float height) { this.sizeHeight = height; return this; }

    public float getPositionX() { return positionX; }
    public float getPositionY() { return positionY; }
    public float getSizeWidth() { return sizeWidth; }
    public float getSizeHeight() { return sizeHeight; }

    public Vector2f getLocalMouse(float x, float y) {
        return new Vector2f(x - positionX, y - positionY);
    }

    public Vector2f getWorldMouse(float localX, float localY) {
        float x = localX, y = localY;
        UIElement current = this;
        while (current != null) {
            x += current.positionX;
            y += current.positionY;
            current = current.parent;
        }
        return new Vector2f(x, y);
    }

    public Vector2f worldToLocal(Vector2f world) {
        float x = world.x, y = world.y;
        UIElement current = this;
        while (current != null) {
            x -= current.positionX;
            y -= current.positionY;
            current = current.parent;
        }
        return new Vector2f(x, y);
    }

    public Vector2f localToWorld(Vector2f local) {
        float x = local.x, y = local.y;
        UIElement current = this;
        while (current != null) {
            x += current.positionX;
            y += current.positionY;
            current = current.parent;
        }
        return new Vector2f(x, y);
    }

    public UIElement startDrag(Object draggingObject, IGuiTexture dragTexture) {
        return this;
    }

    public UIElement startDrag(Object draggingObject) {
        return startDrag(draggingObject, null);
    }

    public UIElement setOnClick(Consumer<UIEvent> listener) {
        return addEventListener("click", listener);
    }

    public Component[] getTooltips() { return style.tooltips; }

    public void drawBackgroundTexture(GUIContext context) {
        if (style.backgroundTexture != null) style.backgroundTexture.draw(context, getPositionX(), getPositionY(), getSizeWidth(), getSizeHeight());
    }

    public void drawBackgroundOverlay(GUIContext context) {
        if (style.overlayTexture != null) style.overlayTexture.draw(context, getPositionX(), getPositionY(), getSizeWidth(), getSizeHeight());
    }

    public void drawContents(GUIContext context) {
        for (UIElement child : new ArrayList<>(children)) {
            if (!child.visible) continue;
            child.draw(context);
        }
    }

    public void drawForeground(GUIContext context) {}

    public void drawBackgroundAdditional(GUIContext context) {}

    public void draw(GUIContext context) {
        if (!visible) return;
        drawBackgroundTexture(context);
        drawContents(context);
        drawBackgroundOverlay(context);
        drawForeground(context);
    }

    protected void onAdded() {}
    protected void onRemoved() {}
}

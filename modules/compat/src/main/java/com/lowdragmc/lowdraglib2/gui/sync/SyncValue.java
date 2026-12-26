package com.lowdragmc.lowdraglib2.gui.sync;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SyncValue<T> {
    private T value;
    private final List<Consumer<T>> listeners = new ArrayList<>();
    private boolean acceptSync;
    private boolean toSync;
    private final String name;
    private final Class<T> type;

    public SyncValue(String name, Class<T> type, T defaultValue) {
        this.name = name;
        this.type = type;
        this.value = defaultValue;
    }

    public String getName() { return name; }
    public Class<T> getType() { return type; }
    public T get() { return value; }
    public T getValue() { return value; }
    public void set(T value) { setValue(value); }
    public void setValue(T value) {
        this.value = value;
        for (Consumer<T> listener : new ArrayList<>(listeners)) listener.accept(value);
    }
    public void addListener(Consumer<T> listener) { if (listener != null) listeners.add(listener); }
    public void setAcceptSync(boolean acceptSync) { this.acceptSync = acceptSync; }
    public boolean isAcceptSync() { return acceptSync; }
    public void setToSync(boolean toSync) { this.toSync = toSync; }
    public boolean isToSync() { return toSync; }
}

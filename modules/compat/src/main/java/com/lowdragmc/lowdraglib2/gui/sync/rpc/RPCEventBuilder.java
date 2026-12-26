package com.lowdragmc.lowdraglib2.gui.sync.rpc;

import java.util.function.Consumer;

public class RPCEventBuilder<T> {
    private final Class<T> type;
    private final Consumer<T> handler;

    public RPCEventBuilder(Class<T> type, Consumer<T> handler) {
        this.type = type;
        this.handler = handler;
    }

    public Class<T> type() { return type; }
    public Consumer<T> handler() { return handler; }

    public static <T> RPCEventBuilder<T> simple(Class<T> type, Consumer<T> handler) {
        return new RPCEventBuilder<>(type, handler);
    }
}

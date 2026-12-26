package com.lowdragmc.lowdraglib2.gui.ui;

public class RPCEventEmitter<T> {
    private Object handler;

    public void send(T value) {
        if (handler != null) {
            // Client/server RPC dispatch is not available in the 1.20.1 compatibility layer.
        }
    }
}

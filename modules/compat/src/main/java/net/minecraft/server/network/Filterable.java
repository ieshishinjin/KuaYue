package net.minecraft.server.network;

import java.util.function.Function;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code Filterable}.
 *
 * @param <T> wrapped value type
 */
public final class Filterable<T> {
    private final T raw;

    private Filterable(T raw) {
        this.raw = raw;
    }

    /** Wraps a value without filtering. */
    public static <T> Filterable<T> passThrough(T value) {
        return new Filterable<>(value);
    }

    /** Returns the wrapped value. */
    public T getRaw() {
        return raw;
    }

    /** Maps the wrapped value. */
    public <R> Filterable<R> map(Function<T, R> mapper) {
        return new Filterable<>(mapper.apply(raw));
    }

    /** Returns the raw value regardless of filtering state. */
    public T get(boolean onlyFiltered) {
        return raw;
    }
}
